package defpackage;

/* renamed from: fC0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C4010fC0 extends AbstractC4763iC0 {
    public static final C4010fC0 b = new C4010fC0(0);
    public static final C4010fC0 c = new C4010fC0(1);
    public final /* synthetic */ int a;

    public /* synthetic */ C4010fC0(int i) {
        this.a = i;
    }

    public final String toString() {
        switch (this.a) {
            case 0:
                return "Corrupt";
            default:
                return "UnknownVersion";
        }
    }
}
