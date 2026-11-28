package defpackage;

/* loaded from: classes.dex */
public final class J72 {
    public final int a;
    public final int b;

    public J72(int i, int i2) {
        this.a = i;
        this.b = i2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof J72)) {
            return false;
        }
        J72 j72 = (J72) obj;
        return this.a == j72.a && this.b == j72.b;
    }

    public final int hashCode() {
        return Integer.hashCode(this.b) + (AbstractC8195vw.C(this.a) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("SpeakerInputPlan(kind=");
        int i = this.a;
        sb.append(i != 1 ? i != 2 ? i != 3 ? "null" : "KALDI_FBANK" : "TORCHAUDIO_MEL" : "RAW_WAVEFORM");
        sb.append(", fixedSamples=");
        return AbstractC5894mj.m(sb, this.b, ")");
    }
}
