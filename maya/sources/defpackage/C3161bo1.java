package defpackage;

/* renamed from: bo1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C3161bo1 extends AbstractC3661do1 {
    public final WF1 a;

    public C3161bo1(WF1 wf1) {
        this.a = wf1;
    }

    @Override // defpackage.AbstractC3661do1
    public final WF1 a() {
        return this.a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C3161bo1) {
            return TX2.b(this.a, ((C3161bo1) obj).a);
        }
        return false;
    }

    public final int hashCode() {
        return this.a.hashCode();
    }
}
