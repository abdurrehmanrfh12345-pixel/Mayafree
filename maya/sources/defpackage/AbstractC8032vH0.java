package defpackage;

import com.getmaya.android.R;
import java.util.Map;

/* renamed from: vH0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC8032vH0 {
    public static final Map a = CP0.f(new C1727Qp1("board.1", Integer.valueOf(R.string.toolsui_chess_step_board_1)), new C1727Qp1("board.2", Integer.valueOf(R.string.toolsui_chess_step_board_2)), new C1727Qp1("pawn.1", Integer.valueOf(R.string.toolsui_chess_step_pawn_1)), new C1727Qp1("pawn.2", Integer.valueOf(R.string.toolsui_chess_step_pawn_2)), new C1727Qp1("rook.1", Integer.valueOf(R.string.toolsui_chess_step_rook_1)), new C1727Qp1("rook.2", Integer.valueOf(R.string.toolsui_chess_step_rook_2)), new C1727Qp1("bishop.1", Integer.valueOf(R.string.toolsui_chess_step_bishop_1)), new C1727Qp1("knight.1", Integer.valueOf(R.string.toolsui_chess_step_knight_1)), new C1727Qp1("knight.2", Integer.valueOf(R.string.toolsui_chess_step_knight_2)), new C1727Qp1("queen.1", Integer.valueOf(R.string.toolsui_chess_step_queen_1)), new C1727Qp1("king.1", Integer.valueOf(R.string.toolsui_chess_step_king_1)), new C1727Qp1("capture.1", Integer.valueOf(R.string.toolsui_chess_step_capture_1)), new C1727Qp1("check.1", Integer.valueOf(R.string.toolsui_chess_step_check_1)), new C1727Qp1("check.2", Integer.valueOf(R.string.toolsui_chess_step_check_2)), new C1727Qp1("check.3", Integer.valueOf(R.string.toolsui_chess_step_check_3)), new C1727Qp1("special.1", Integer.valueOf(R.string.toolsui_chess_step_special_1)), new C1727Qp1("special.2", Integer.valueOf(R.string.toolsui_chess_step_special_2)), new C1727Qp1("special.3", Integer.valueOf(R.string.toolsui_chess_step_special_3)), new C1727Qp1("values.1", Integer.valueOf(R.string.toolsui_chess_step_values_1)), new C1727Qp1("opening.1", Integer.valueOf(R.string.toolsui_chess_step_opening_1)), new C1727Qp1("opening.2", Integer.valueOf(R.string.toolsui_chess_step_opening_2)), new C1727Qp1("opening.3", Integer.valueOf(R.string.toolsui_chess_step_opening_3)), new C1727Qp1("tactics.1", Integer.valueOf(R.string.toolsui_chess_step_tactics_1)), new C1727Qp1("tactics.2", Integer.valueOf(R.string.toolsui_chess_step_tactics_2)), new C1727Qp1("tactics.3", Integer.valueOf(R.string.toolsui_chess_step_tactics_3)), new C1727Qp1("mates.1", Integer.valueOf(R.string.toolsui_chess_step_mates_1)), new C1727Qp1("mates.2", Integer.valueOf(R.string.toolsui_chess_step_mates_2)), new C1727Qp1("mates.3", Integer.valueOf(R.string.toolsui_chess_step_mates_3)));

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:46:0x00c5 A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static int a(String str) {
        switch (str.hashCode()) {
            case -2008465223:
                return !str.equals("special") ? R.string.toolsui_chess_learn_title : R.string.toolsui_chess_lesson_special;
            case -1551739333:
                if (str.equals("tactics")) {
                    return R.string.toolsui_chess_lesson_tactics;
                }
                break;
            case -1388811331:
                if (str.equals("bishop")) {
                    return R.string.toolsui_chess_lesson_bishop;
                }
                break;
            case -1263184552:
                if (str.equals("opening")) {
                    return R.string.toolsui_chess_lesson_opening;
                }
                break;
            case -1126830451:
                if (str.equals("knight")) {
                    return R.string.toolsui_chess_lesson_knight;
                }
                break;
            case -823812830:
                if (str.equals("values")) {
                    return R.string.toolsui_chess_lesson_values;
                }
                break;
            case 3292055:
                if (str.equals("king")) {
                    return R.string.toolsui_chess_lesson_king;
                }
                break;
            case 3433608:
                if (str.equals("pawn")) {
                    return R.string.toolsui_chess_lesson_pawn;
                }
                break;
            case 3506393:
                if (str.equals("rook")) {
                    return R.string.toolsui_chess_lesson_rook;
                }
                break;
            case 93908710:
                if (str.equals("board")) {
                    return R.string.toolsui_chess_lesson_board;
                }
                break;
            case 94627080:
                if (str.equals("check")) {
                    return R.string.toolsui_chess_lesson_check;
                }
                break;
            case 103668238:
                if (str.equals("mates")) {
                    return R.string.toolsui_chess_lesson_mates;
                }
                break;
            case 107943722:
                if (str.equals("queen")) {
                    return R.string.toolsui_chess_lesson_queen;
                }
                break;
            case 552585030:
                if (str.equals("capture")) {
                    return R.string.toolsui_chess_lesson_capture;
                }
                break;
        }
    }
}
