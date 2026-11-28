package defpackage;

import java.io.Closeable;
import java.util.zip.Deflater;
import java.util.zip.Inflater;

/* renamed from: q91, reason: case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C6752q91 implements Closeable {
    public final /* synthetic */ int N;
    public final boolean O;
    public final C1945Ss P;
    public final Object Q;
    public final Closeable R;

    /* JADX WARN: Type inference failed for: r3v1, types: [Ss, java.lang.Object, r72] */
    /* JADX WARN: Type inference failed for: r3v2, types: [Ss, java.lang.Object] */
    public C6752q91(boolean z, int i) {
        this.N = i;
        switch (i) {
            case 1:
                this.O = z;
                ?? obj = new Object();
                this.P = obj;
                Inflater inflater = new Inflater(true);
                this.Q = inflater;
                this.R = new C3947ex0((InterfaceC6994r72) obj, inflater);
                return;
            default:
                this.O = z;
                ?? obj2 = new Object();
                this.P = obj2;
                Deflater deflater = new Deflater(-1, true);
                this.Q = deflater;
                this.R = new C6592pW(obj2, deflater);
                return;
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        switch (this.N) {
            case 0:
                ((C6592pW) this.R).close();
                return;
            default:
                ((C3947ex0) this.R).close();
                return;
        }
    }
}
