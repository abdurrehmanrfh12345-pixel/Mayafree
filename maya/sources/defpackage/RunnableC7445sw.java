package defpackage;

import java.util.LinkedHashMap;

/* renamed from: sw, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final /* synthetic */ class RunnableC7445sw implements Runnable {
    public final /* synthetic */ int N;
    public final /* synthetic */ C8945yw O;
    public final /* synthetic */ String P;
    public final /* synthetic */ C4836iU1 Q;
    public final /* synthetic */ InterfaceC6683ps2 R;

    public /* synthetic */ RunnableC7445sw(C8945yw c8945yw, String str, C4836iU1 c4836iU1, InterfaceC6683ps2 interfaceC6683ps2, int i) {
        this.N = i;
        this.O = c8945yw;
        this.P = str;
        this.Q = c4836iU1;
        this.R = interfaceC6683ps2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.N) {
            case 0:
                C8945yw c8945yw = this.O;
                String str = this.P;
                C4836iU1 c4836iU1 = this.Q;
                InterfaceC6683ps2 interfaceC6683ps2 = this.R;
                c8945yw.getClass();
                c8945yw.toString();
                c8945yw.N.f(str, c4836iU1, interfaceC6683ps2);
                c8945yw.o();
                c8945yw.B();
                c8945yw.I();
                if (c8945yw.m0 == 4) {
                    c8945yw.y();
                    return;
                }
                return;
            case 1:
                C8945yw c8945yw2 = this.O;
                c8945yw2.getClass();
                c8945yw2.toString();
                c8945yw2.N.f(this.P, this.Q, this.R);
                c8945yw2.I();
                return;
            default:
                C8945yw c8945yw3 = this.O;
                c8945yw3.getClass();
                c8945yw3.toString();
                C0454Ej c0454Ej = c8945yw3.N;
                LinkedHashMap linkedHashMap = c0454Ej.a;
                String str2 = this.P;
                C6183ns2 c6183ns2 = (C6183ns2) linkedHashMap.get(str2);
                C4836iU1 c4836iU12 = this.Q;
                InterfaceC6683ps2 interfaceC6683ps22 = this.R;
                if (c6183ns2 == null) {
                    c6183ns2 = new C6183ns2(c4836iU12, interfaceC6683ps22);
                    linkedHashMap.put(str2, c6183ns2);
                }
                c6183ns2.d = true;
                c0454Ej.f(str2, c4836iU12, interfaceC6683ps22);
                c8945yw3.I();
                return;
        }
    }
}
