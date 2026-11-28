package defpackage;

import java.io.Closeable;
import java.io.IOException;
import java.io.InputStream;
import java.nio.charset.Charset;
import java.util.regex.Pattern;

/* loaded from: classes2.dex */
public final class YE1 implements Closeable {
    public KK1 N;
    public final /* synthetic */ int O;
    public final long P;
    public final InterfaceC5434kt Q;
    public final Object R;

    public /* synthetic */ YE1(Object obj, long j, InterfaceC5434kt interfaceC5434kt, int i) {
        this.O = i;
        this.R = obj;
        this.P = j;
        this.Q = interfaceC5434kt;
    }

    public final InputStream c() {
        return w().q0();
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        AbstractC1013Js2.d(w());
    }

    public final byte[] d() {
        long g = g();
        if (g > 2147483647L) {
            throw new IOException(AT0.e(g, "Cannot buffer entire body for content length: "));
        }
        InterfaceC5434kt w = w();
        try {
            byte[] F = w.F();
            PZ2.s(w, null);
            int length = F.length;
            if (g == -1 || g == length) {
                return F;
            }
            throw new IOException("Content-Length (" + g + ") and stream length (" + length + ") disagree");
        } finally {
        }
    }

    public final long g() {
        switch (this.O) {
            case 0:
                return this.P;
            default:
                return this.P;
        }
    }

    public final C5744m71 m() {
        Object obj = this.R;
        switch (this.O) {
            case 0:
                String str = (String) obj;
                if (str == null) {
                    return null;
                }
                Pattern pattern = C5744m71.d;
                return AbstractC7583tU.d(str);
            default:
                return (C5744m71) obj;
        }
    }

    public final InterfaceC5434kt w() {
        switch (this.O) {
            case 0:
                return this.Q;
            default:
                return this.Q;
        }
    }

    public final String y() {
        Charset charset;
        InterfaceC5434kt w = w();
        try {
            C5744m71 m = m();
            if (m == null || (charset = m.a(GC.a)) == null) {
                charset = GC.a;
            }
            String p0 = w.p0(AbstractC1013Js2.s(w, charset));
            PZ2.s(w, null);
            return p0;
        } finally {
        }
    }
}
