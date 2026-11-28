package defpackage;

/* loaded from: classes.dex */
public final class C82 extends J03 {
    public final int a;

    public C82(int i) {
        this.a = i;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C82) && this.a == ((C82) obj).a;
    }

    public final int hashCode() {
        return AbstractC8195vw.C(this.a);
    }

    public final String toString() {
        String str;
        StringBuilder sb = new StringBuilder("Hold(why=");
        switch (this.a) {
            case 1:
                str = "AGENTIC";
                break;
            case 2:
                str = "CUT";
                break;
            case 3:
                str = "NOT_USERS_TURN";
                break;
            case 4:
                str = "ALREADY_NUDGED";
                break;
            case 5:
                str = "TOOL_RUNNING";
                break;
            case 6:
                str = "CONFIRM_PENDING";
                break;
            case 7:
                str = "BACKGROUND_JOB";
                break;
            case 8:
                str = "NO_PROMISE";
                break;
            case 9:
                str = "QUESTION";
                break;
            case 10:
                str = "PROMISE_BEFORE_CALL";
                break;
            default:
                str = "null";
                break;
        }
        sb.append(str);
        sb.append(")");
        return sb.toString();
    }
}
