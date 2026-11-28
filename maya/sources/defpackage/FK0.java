package defpackage;

import java.util.List;

/* loaded from: classes.dex */
public abstract class FK0 {
    public static final List a = TK.m(2, 3, 4);

    public static int a(String str, String str2, String str3) {
        if (str.equals("bad_request") && str3.length() == 0 && (str2.equals("unknown_type") || str2.length() == 0)) {
            return 1;
        }
        if (b(str3, str2, "old_app")) {
            return 8;
        }
        if (b(str3, str2, "not_host")) {
            return 3;
        }
        if (b(str3, str2, "too_few") || b(str3, str2, "players")) {
            return 4;
        }
        if (b(str3, str2, "full")) {
            return 5;
        }
        if (b(str3, str2, "started")) {
            return 6;
        }
        if (str.equals("already") || b(str3, str2, "lobby") || b(str3, str2, "in_room")) {
            return 2;
        }
        return (str.equals("room_closed") || str.equals("not_found") || b(str3, str2, "left")) ? 7 : 9;
    }

    public static final boolean b(String str, String str2, String str3) {
        return TX2.b(str, str3) || TX2.b(str2, str3);
    }
}
