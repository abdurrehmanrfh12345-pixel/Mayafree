package defpackage;

/* renamed from: i82, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C4749i82 {
    public static final C4749i82 g = new C4749i82(0, false, false, false, 0.0f, 0.0f);
    public final int a;
    public final boolean b;
    public final boolean c;
    public final boolean d;
    public final float e;
    public final float f;

    public C4749i82(int i, boolean z, boolean z2, boolean z3, float f, float f2) {
        this.a = i;
        this.b = z;
        this.c = z2;
        this.d = z3;
        this.e = f;
        this.f = f2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C4749i82)) {
            return false;
        }
        C4749i82 c4749i82 = (C4749i82) obj;
        return this.a == c4749i82.a && this.b == c4749i82.b && this.c == c4749i82.c && this.d == c4749i82.d && Float.compare(this.e, c4749i82.e) == 0 && Float.compare(this.f, c4749i82.f) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(this.f) + AbstractC3830eU.g(this.e, AbstractC2628Zg2.h(AbstractC2628Zg2.h(AbstractC2628Zg2.h(Integer.hashCode(this.a) * 31, 31, this.b), 31, this.c), 31, this.d), 31);
    }

    public final String toString() {
        return "SpeechSpan(voicedFrames=" + this.a + ", leading=" + this.b + ", single=" + this.c + ", endsVoiced=" + this.d + ", from=" + this.e + ", to=" + this.f + ")";
    }
}
