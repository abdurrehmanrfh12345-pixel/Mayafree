package defpackage;

import android.content.Context;
import com.getmaya.android.R;
import java.util.Collections;

/* loaded from: classes.dex */
public final class XQ extends AbstractC5016jD0 implements InterfaceC0439Ef0 {
    public final /* synthetic */ int O = 1;
    public final /* synthetic */ boolean P;
    public final /* synthetic */ String Q;
    public final /* synthetic */ Object R;
    public final /* synthetic */ Object S;
    public final /* synthetic */ Object T;
    public final /* synthetic */ Object U;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public XQ(Context context, C9148zk0 c9148zk0, boolean z, C6675pq2 c6675pq2, String str, InterfaceC1367Nd1 interfaceC1367Nd1) {
        super(0);
        this.R = context;
        this.S = c9148zk0;
        this.P = z;
        this.T = c6675pq2;
        this.Q = str;
        this.U = interfaceC1367Nd1;
    }

    @Override // defpackage.InterfaceC0439Ef0
    public final Object a() {
        switch (this.O) {
            case 0:
                if (this.P) {
                    C6986r52 c6986r52 = (C6986r52) this.R;
                    String str = this.Q;
                    if (c6986r52.contains(str)) {
                        c6986r52.remove(str);
                    } else {
                        c6986r52.add(str);
                    }
                } else {
                    C3067bR c3067bR = (C3067bR) this.T;
                    ((InterfaceC0543Ff0) this.S).l(Collections.singletonList(new C1851Ru1(c3067bR.a, K03.c(c3067bR.b))));
                    ((InterfaceC0439Ef0) this.U).a();
                }
                return C0589Fq2.a;
            default:
                C0979Jk0 c0979Jk0 = C0979Jk0.a;
                String str2 = ((C9148zk0) this.S).a;
                c0979Jk0.g(str2);
                KX2.d(C0979Jk0.c, null, 0, new C0563Fk0(null, ((Context) this.R).getApplicationContext(), str2), 3);
                boolean z = this.P;
                String str3 = this.Q;
                C6675pq2 c6675pq2 = (C6675pq2) this.T;
                ((InterfaceC1367Nd1) this.U).setValue(z ? c6675pq2.a(new Object[]{str3}, R.string.settings_voice_guardian_deleted_in_use) : c6675pq2.a(new Object[]{str3}, R.string.settings_voice_guardian_deleted));
                return C0589Fq2.a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public XQ(boolean z, C6986r52 c6986r52, String str, InterfaceC0543Ff0 interfaceC0543Ff0, C3067bR c3067bR, InterfaceC0439Ef0 interfaceC0439Ef0) {
        super(0);
        this.P = z;
        this.R = c6986r52;
        this.Q = str;
        this.S = interfaceC0543Ff0;
        this.T = c3067bR;
        this.U = interfaceC0439Ef0;
    }
}
