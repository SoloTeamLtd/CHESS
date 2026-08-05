package edu.iv.javacourse.piece;

import edu.iv.javacourse.board.Color;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

import java.util.stream.Stream;

import static org.assertj.core.api.Assertions.*;

public class PieceCodeIntegrationTest {

    @Test
    void shouldThrowExceptionWhenColorIsNull() {
        assertThatNullPointerException().isThrownBy(() -> new Knight(null))
                .withMessage("Color can't be null");
    }

    @ParameterizedTest
    @MethodSource("providePieces")
    void shouldReturnCorrectColorAndPieceTypeCode(Piece piece, Color currentColor, String pieceTypeCode) {
        assertThat(piece.getColor()).isEqualTo(currentColor);
        assertThat(piece.getCode()).isEqualTo(pieceTypeCode);
    }

    private static Stream<Arguments> providePieces() {
        return Stream.of(
                // WHITE
                Arguments.of(new King(Color.WHITE), "WHITE", "K"),
                Arguments.of(new Queen(Color.WHITE), "WHITE", "Q"),
                Arguments.of(new Rook(Color.WHITE), "WHITE", "R"),
                Arguments.of(new Knight(Color.WHITE), "WHITE", "N"),
                Arguments.of(new Bishop(Color.WHITE), "WHITE", "B"),
                Arguments.of(new Pawn(Color.WHITE), "WHITE", "P"),

                //BLACK
                Arguments.of(new King(Color.BLACK), "BLACK", "k"),
                Arguments.of(new Queen(Color.BLACK), "BLACK", "q"),
                Arguments.of(new Rook(Color.BLACK), "BLACK", "r"),
                Arguments.of(new Knight(Color.BLACK), "BLACK", "n"),
                Arguments.of(new Bishop(Color.BLACK), "BLACK", "b"),
                Arguments.of(new Pawn(Color.BLACK), "BLACK", "p")
        );
    }

}
