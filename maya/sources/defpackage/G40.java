package defpackage;

/* loaded from: classes.dex */
public final class G40 {
    public final int a;
    public final boolean b;
    public final boolean c;
    public final int d;

    public /* synthetic */ G40() {
        this(50, 24000, false, false);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof G40)) {
            return false;
        }
        G40 g40 = (G40) obj;
        return this.a == g40.a && this.b == g40.b && this.c == g40.c && this.d == g40.d;
    }

    public final int hashCode() {
        return Integer.hashCode(this.d) + AbstractC2628Zg2.h(AbstractC2628Zg2.h(Integer.hashCode(this.a) * 31, 31, this.b), 31, this.c);
    }

    public final String toString() {
        return "EngineSettings(maxTokensPerChunk=" + this.a + ", padShortInputs=" + this.b + ", appendTerminalPunctuation=" + this.c + ", sampleRate=" + this.d + ")";
    }

    public G40(int i, int i2, boolean z, boolean z2) {
        this.a = i;
        this.b = z;
        this.c = z2;
        this.d = i2;
    }
}
