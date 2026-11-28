package defpackage;

import java.util.concurrent.RejectedExecutionException;

/* renamed from: pw, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final /* synthetic */ class C6696pw implements InterfaceC2269Vv {
    public final /* synthetic */ C8945yw N;

    public /* synthetic */ C6696pw(C8945yw c8945yw) {
        this.N = c8945yw;
    }

    @Override // defpackage.InterfaceC2269Vv
    public Object p(C2165Uv c2165Uv) {
        C8945yw c8945yw = this.N;
        c8945yw.getClass();
        try {
            c8945yw.P.execute(new D7(14, c8945yw, c2165Uv));
            return "isMeteringRepeatingAttached";
        } catch (RejectedExecutionException unused) {
            c2165Uv.c(new RuntimeException("Unable to check if MeteringRepeating is attached. Camera executor shut down."));
            return "isMeteringRepeatingAttached";
        }
    }
}
