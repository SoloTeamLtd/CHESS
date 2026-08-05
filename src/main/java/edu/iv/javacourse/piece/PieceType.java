package edu.iv.javacourse.piece;

import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter
@AllArgsConstructor
public enum PieceType {
    KING("k"),
    QUEEN("q"),
    ROOK("r"),
    KNIGHT("n"),
    BISHOP("b"),
    PAWN("p");

    public final String pieceTypeCode;
}
