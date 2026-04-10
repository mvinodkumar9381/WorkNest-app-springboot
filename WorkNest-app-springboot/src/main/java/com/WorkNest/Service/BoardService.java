package com.WorkNest.Service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.WorkNest.Entity.Board;
import com.WorkNest.Entity.BoardCard;
import com.WorkNest.Entity.BoardColumn;
import com.WorkNest.Repository.BoardCardRepository;
import com.WorkNest.Repository.BoardColumnRepository;
import com.WorkNest.Repository.BoardRepository;
import com.WorkNest.Repository.IssueRepository;

@Service
public class BoardService {

    @Autowired
    private BoardRepository boardRepo;

    @Autowired
    private BoardColumnRepository boardColumnRepo;

    @Autowired
    private BoardCardRepository boardCardRepo;
    
    @Autowired
    private IssueRepository issueRepo;

    public Board createBoard(Board board) {
        return boardRepo.save(board);
    }

    public List<Board> getAllBoards() {
        return boardRepo.findAll();
    }
    
    public Board getBoardById(Long id) {
        return boardRepo.findById(id).orElseThrow(() -> new RuntimeException("Board not found"));
    }

    public BoardColumn addColumn(Long boardId, BoardColumn column) {
        Board board = getBoardById(boardId);
        column.setBoard(board);
        return boardColumnRepo.save(column);
    }

    @Transactional
    public BoardCard addCard(Long boardId, Long columnId, Long issueId) {
        BoardColumn column = boardColumnRepo.findById(columnId)
                .orElseThrow(() -> new RuntimeException("Column not found"));
        
        long count = boardCardRepo.countByBoardIdAndColumnId(boardId, columnId);
        if (column.getWipLimit() != null && count >= column.getWipLimit()) {
            throw new RuntimeException("WIP Limit reached for column: " + column.getName());
        }

        BoardCard card = new BoardCard();
        card.setBoardId(boardId);
        card.setColumn(column); // Set relation
        card.setIssueId(issueId);
        card.setPosition((int) count + 1); // Append to end

        return boardCardRepo.save(card);
    }

    @Transactional
    public void moveCard(Long cardId, Long targetColumnId, Integer newPosition) {
        BoardCard card = boardCardRepo.findById(cardId)
                .orElseThrow(() -> new RuntimeException("Card not found"));
        
        BoardColumn targetColumn = boardColumnRepo.findById(targetColumnId)
                .orElseThrow(() -> new RuntimeException("Target Column not found"));

        // Check WIP limit if moving to a different column
        if (!card.getColumn().getId().equals(targetColumnId)) {
             long count = boardCardRepo.countByBoardIdAndColumnId(card.getBoardId(), targetColumnId);
             if (targetColumn.getWipLimit() != null && count >= targetColumn.getWipLimit()) {
                 throw new RuntimeException("WIP Limit reached for target column");
             }
        }

        card.setColumn(targetColumn);
        card.setPosition(newPosition);
        boardCardRepo.save(card);
        
        // Note: Ideally we should re-position other cards, but keeping simple for now as per requirement
    }
}