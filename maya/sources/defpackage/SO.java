package defpackage;

/* loaded from: classes.dex */
public final class SO {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;

    public /* synthetic */ SO(Object obj, int i) {
        this.a = i;
        this.b = obj;
    }

    public final void a() {
        switch (this.a) {
            case 0:
                TO to = (TO) this.b;
                to.z--;
                return;
            default:
                C7736u52 c7736u52 = (C7736u52) this.b;
                c7736u52.j--;
                return;
        }
    }

    public final void b() {
        switch (this.a) {
            case 0:
                ((TO) this.b).z++;
                return;
            default:
                ((C7736u52) this.b).j++;
                return;
        }
    }
}
