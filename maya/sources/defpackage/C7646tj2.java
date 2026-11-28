package defpackage;

/* renamed from: tj2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C7646tj2 extends AbstractC5016jD0 implements InterfaceC0543Ff0 {
    public final /* synthetic */ int O;
    public final /* synthetic */ String P;
    public final /* synthetic */ LJ0 Q;
    public final /* synthetic */ boolean R;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C7646tj2(String str, LJ0 lj0, boolean z, int i) {
        super(1);
        this.O = i;
        this.P = str;
        this.Q = lj0;
        this.R = z;
    }

    @Override // defpackage.InterfaceC0543Ff0
    public final Object l(Object obj) {
        LJ0 lj0 = this.Q;
        String str = this.P;
        boolean z = this.R;
        switch (this.O) {
            case 0:
                String str2 = (String) obj;
                C6139nh2 c6139nh2 = C6139nh2.a;
                return z ? AbstractC3830eU.l(GZ2.z(str2, "/data/data/com.termux/files/usr"), "; ", GZ2.v(str2, lj0, "/data/data/com.termux/files/home"), "\n", str) : AbstractC5894mj.j(AT0.i("export MAYA_RUN=", str2, "; { echo $$ > \"", AbstractC1815Rl1.g("${TMPDIR:-/data/data/com.termux/files/usr/tmp}/maya-run-", str2, ".pid"), "\"; } 2>/dev/null\n"), str);
            default:
                String str3 = (String) obj;
                C6139nh2 c6139nh22 = C6139nh2.a;
                return z ? AbstractC3830eU.l(GZ2.z(str3, "/data/data/com.termux/files/usr"), "; ", GZ2.v(str3, lj0, "/data/data/com.termux/files/home"), "; ", str) : str;
        }
    }
}
