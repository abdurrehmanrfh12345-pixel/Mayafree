package defpackage;

/* renamed from: vj, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C8143vj implements InterfaceC2527Yh1 {
    public static final C8143vj a = new Object();
    public static final C4106fa0 b = C4106fa0.b("requestTimeMs");
    public static final C4106fa0 c = C4106fa0.b("requestUptimeMs");
    public static final C4106fa0 d = C4106fa0.b("clientInfo");
    public static final C4106fa0 e = C4106fa0.b("logSource");
    public static final C4106fa0 f = C4106fa0.b("logSourceName");
    public static final C4106fa0 g = C4106fa0.b("logEvent");
    public static final C4106fa0 h = C4106fa0.b("qosTier");

    @Override // defpackage.U30
    public final void a(Object obj, Object obj2) {
        InterfaceC2631Zh1 interfaceC2631Zh1 = (InterfaceC2631Zh1) obj2;
        C6902ql c6902ql = (C6902ql) ((AbstractC3048bM0) obj);
        interfaceC2631Zh1.d(b, c6902ql.a);
        interfaceC2631Zh1.d(c, c6902ql.b);
        interfaceC2631Zh1.a(d, c6902ql.c);
        interfaceC2631Zh1.a(e, c6902ql.d);
        interfaceC2631Zh1.a(f, c6902ql.e);
        interfaceC2631Zh1.a(g, c6902ql.f);
        interfaceC2631Zh1.a(h, c6902ql.g);
    }
}
