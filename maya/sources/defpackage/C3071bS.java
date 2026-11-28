package defpackage;

import org.json.JSONArray;
import org.json.JSONObject;

/* renamed from: bS, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C3071bS extends AbstractC5016jD0 implements InterfaceC0543Ff0 {
    public final /* synthetic */ int O;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C3071bS(int i, int i2) {
        super(i);
        this.O = i2;
    }

    @Override // defpackage.InterfaceC0543Ff0
    public final Object l(Object obj) {
        Object rk1;
        Object rk12;
        Object rk13;
        Object rk14;
        Object rk15;
        Object rk16;
        Object rk17;
        Object rk18;
        Object rk19;
        Object rk110;
        Object rk111;
        switch (this.O) {
            case 0:
                try {
                    rk1 = new JSONArray((String) obj);
                } catch (Throwable th) {
                    rk1 = new RK1(th);
                }
                return Boolean.valueOf(!(rk1 instanceof RK1));
            case 1:
                try {
                    rk12 = new JSONObject((String) obj);
                } catch (Throwable th2) {
                    rk12 = new RK1(th2);
                }
                return Boolean.valueOf(!(rk12 instanceof RK1));
            case 2:
                try {
                    rk13 = new JSONObject((String) obj);
                } catch (Throwable th3) {
                    rk13 = new RK1(th3);
                }
                return Boolean.valueOf(!(rk13 instanceof RK1));
            case 3:
                try {
                    rk14 = new JSONObject((String) obj);
                } catch (Throwable th4) {
                    rk14 = new RK1(th4);
                }
                return Boolean.valueOf(!(rk14 instanceof RK1));
            case 4:
                try {
                    rk15 = Boolean.valueOf(new JSONObject((String) obj).has("payload"));
                } catch (Throwable th5) {
                    rk15 = new RK1(th5);
                }
                Object obj2 = Boolean.FALSE;
                if (rk15 instanceof RK1) {
                    rk15 = obj2;
                }
                return (Boolean) rk15;
            case 5:
                try {
                    rk16 = new JSONObject((String) obj);
                } catch (Throwable th6) {
                    rk16 = new RK1(th6);
                }
                return Boolean.valueOf(!(rk16 instanceof RK1));
            case 6:
                try {
                    rk17 = new JSONObject((String) obj);
                } catch (Throwable th7) {
                    rk17 = new RK1(th7);
                }
                return Boolean.valueOf(!(rk17 instanceof RK1));
            case 7:
                try {
                    new JSONObject((String) obj);
                    rk18 = Boolean.TRUE;
                } catch (Throwable th8) {
                    rk18 = new RK1(th8);
                }
                Object obj3 = Boolean.FALSE;
                if (rk18 instanceof RK1) {
                    rk18 = obj3;
                }
                return (Boolean) rk18;
            case 8:
                try {
                    new JSONObject((String) obj);
                    rk19 = Boolean.TRUE;
                } catch (Throwable th9) {
                    rk19 = new RK1(th9);
                }
                Object obj4 = Boolean.FALSE;
                if (rk19 instanceof RK1) {
                    rk19 = obj4;
                }
                return (Boolean) rk19;
            case 9:
                try {
                    rk110 = new JSONObject((String) obj);
                } catch (Throwable th10) {
                    rk110 = new RK1(th10);
                }
                return Boolean.valueOf(!(rk110 instanceof RK1));
            case 10:
                try {
                    rk111 = new JSONArray((String) obj);
                } catch (Throwable th11) {
                    rk111 = new RK1(th11);
                }
                return Boolean.valueOf(!(rk111 instanceof RK1));
            default:
                C2869ae0 c2869ae0 = (C2869ae0) obj;
                return "'" + c2869ae0.a() + "' " + c2869ae0.b();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3071bS(RW rw) {
        super(1);
        this.O = 11;
    }
}
