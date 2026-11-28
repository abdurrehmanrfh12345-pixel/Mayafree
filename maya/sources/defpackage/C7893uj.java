package defpackage;

/* renamed from: uj, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C7893uj implements InterfaceC2527Yh1 {
    public static final C7893uj a = new Object();
    public static final C4106fa0 b = C4106fa0.b("eventTimeMs");
    public static final C4106fa0 c = C4106fa0.b("eventCode");
    public static final C4106fa0 d = C4106fa0.b("eventUptimeMs");
    public static final C4106fa0 e = C4106fa0.b("sourceExtension");
    public static final C4106fa0 f = C4106fa0.b("sourceExtensionJsonProto3");
    public static final C4106fa0 g = C4106fa0.b("timezoneOffsetSeconds");
    public static final C4106fa0 h = C4106fa0.b("networkConnectionInfo");

    @Override // defpackage.U30
    public final void a(Object obj, Object obj2) {
        InterfaceC2631Zh1 interfaceC2631Zh1 = (InterfaceC2631Zh1) obj2;
        C6652pl c6652pl = (C6652pl) ((AbstractC2797aM0) obj);
        interfaceC2631Zh1.d(b, c6652pl.a);
        interfaceC2631Zh1.a(c, c6652pl.b);
        interfaceC2631Zh1.d(d, c6652pl.c);
        interfaceC2631Zh1.a(e, c6652pl.d);
        interfaceC2631Zh1.a(f, c6652pl.e);
        interfaceC2631Zh1.d(g, c6652pl.f);
        interfaceC2631Zh1.a(h, c6652pl.g);
    }
}
