package defpackage;

import com.getmaya.android.data.memory.search.MemEmbedNative;

/* renamed from: b30, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C2972b30 implements InterfaceC9186zt2 {
    public final C0863Ih0 N;
    public long O;
    public final String P;

    public C2972b30(C0863Ih0 c0863Ih0, long j, String str) {
        this.N = c0863Ih0;
        this.O = j;
        this.P = str;
    }

    @Override // defpackage.InterfaceC9186zt2
    public final float[] Q(String str) {
        float[] c = c("title: none | text: ".concat(str));
        if (c != null) {
            return AbstractC7062rO2.a(c);
        }
        return null;
    }

    public final synchronized float[] c(String str) {
        long j = this.O;
        if (j == 0) {
            return null;
        }
        return MemEmbedNative.nativeEmbed(j, C0863Ih0.c(this.N, str));
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final synchronized void close() {
        long j = this.O;
        this.O = 0L;
        if (j != 0) {
            MemEmbedNative.nativeClose(j);
        }
    }

    @Override // defpackage.InterfaceC9186zt2
    public final String getTag() {
        return this.P;
    }

    @Override // defpackage.InterfaceC9186zt2
    public final float[] n0(String str) {
        float[] c = c("task: search result | query: ".concat(str));
        if (c != null) {
            return AbstractC7062rO2.a(c);
        }
        return null;
    }
}
