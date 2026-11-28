package defpackage;

import java.util.HashMap;

/* renamed from: Xo2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C2452Xo2 {
    public final C2125Ul a;
    public final String b = "FIREBASE_ML_SDK";
    public final C7230s40 c;
    public final InterfaceC0685Go2 d;
    public final C2556Yo2 e;

    public C2452Xo2(C2125Ul c2125Ul, C7230s40 c7230s40, InterfaceC0685Go2 interfaceC0685Go2, C2556Yo2 c2556Yo2) {
        this.a = c2125Ul;
        this.c = c7230s40;
        this.d = interfaceC0685Go2;
        this.e = c2556Yo2;
    }

    /* JADX WARN: Type inference failed for: r0v9, types: [java.lang.Object, in1] */
    public final void a(C4149fl c4149fl) {
        C2125Ul c2125Ul = this.a;
        if (c2125Ul == null) {
            throw new NullPointerException("Null transportContext");
        }
        String str = this.b;
        if (str == null) {
            throw new NullPointerException("Null transportName");
        }
        InterfaceC0685Go2 interfaceC0685Go2 = this.d;
        if (interfaceC0685Go2 == null) {
            throw new NullPointerException("Null transformer");
        }
        C7230s40 c7230s40 = this.c;
        if (c7230s40 == null) {
            throw new NullPointerException("Null encoding");
        }
        C2556Yo2 c2556Yo2 = this.e;
        c2556Yo2.getClass();
        String str2 = c2125Ul.a;
        if (str2 == null) {
            throw new NullPointerException("Null backendName");
        }
        EnumC7763uC1 enumC7763uC1 = c4149fl.b;
        String concat = enumC7763uC1 == null ? "".concat(" priority") : "";
        if (!concat.isEmpty()) {
            throw new IllegalStateException("Missing required properties:".concat(concat));
        }
        C2125Ul c2125Ul2 = new C2125Ul(str2, c2125Ul.b, enumC7763uC1);
        ?? obj = new Object();
        obj.f = new HashMap();
        obj.d = Long.valueOf(c2556Yo2.a.a());
        obj.e = Long.valueOf(c2556Yo2.b.a());
        obj.a = str;
        obj.c = new R30(c7230s40, (byte[]) interfaceC0685Go2.apply(c4149fl.a));
        obj.b = null;
        C4400gl f = obj.f();
        SV sv = (SV) c2556Yo2.c;
        sv.getClass();
        sv.b.execute(new PB(sv, c2125Ul2, f));
    }
}
