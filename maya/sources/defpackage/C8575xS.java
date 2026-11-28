package defpackage;

/* renamed from: xS, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C8575xS {
    public final C3419cq1 a = AbstractC6217o03.g(C7825uS.a, C7562tO2.d0);

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof C8575xS) {
            return TX2.b((AbstractC8325wS) ((C8575xS) obj).a.getValue(), (AbstractC8325wS) this.a.getValue());
        }
        return false;
    }

    public final int hashCode() {
        return ((AbstractC8325wS) this.a.getValue()).hashCode();
    }

    public final String toString() {
        return "ContextMenuState(status=" + ((AbstractC8325wS) this.a.getValue()) + ')';
    }
}
