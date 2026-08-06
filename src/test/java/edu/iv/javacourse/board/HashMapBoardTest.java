package edu.iv.javacourse.board;

import edu.iv.javacourse.piece.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.*;

class HashMapBoardTest {

    private HashMapBoard board;

    private final Coordinates coordinates1 = new Coordinates(File.G, 1);
    private final Coordinates coordinates2 = new Coordinates(File.B, 8);
    private final Coordinates coordinates3 = new Coordinates(File.E, 1);

    private final Piece whiteKnight = new Knight(Color.WHITE);
    private final Piece blackKnight = new Knight(Color.BLACK);
    private final Piece whiteKing = new King(Color.WHITE);

    @BeforeEach
    void setup() {
        board = new HashMapBoard();
    }

    @Test
    void shouldGetAndSetPieceCorrectly() {
        board.setPiece(coordinates1, whiteKnight);
        assertThat(board.getPiece(coordinates1).get()).isEqualTo(whiteKnight);
        assertThat(board.getPiece(coordinates2)).isEmpty();

        assertThatNullPointerException().isThrownBy(() -> board.setPiece(null, blackKnight))
                .withMessage("Coordinates can't be null");
        assertThatNullPointerException().isThrownBy(() -> board.setPiece(coordinates2, null))
                .withMessage("Cannot set a null piece.");
    }

    @Test
    void shouldRemovePieceCorrectly() {
        board.setPiece(coordinates2, blackKnight);
        board.removePiece(coordinates2);
        assertThat(board.getPiece(coordinates2).isEmpty());
    }

    @Test
    void shouldReturnIsSquareEmptyIsTrue() {
        assertThat(board.isSquareEmpty(coordinates3)).isTrue();
    }

/*    @Test
    void shouldMakeCopyCorrectly() {
        Board copy = board.makeCopy();
        assertThat(copy.findAllPieces())
    }*/
}


