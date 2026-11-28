package defpackage;

import com.getmaya.android.ui.browser.BrowserActivity;
import java.util.Iterator;

/* renamed from: ys, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C8929ys extends AbstractC5016jD0 implements InterfaceC0439Ef0 {
    public final /* synthetic */ int O;
    public final /* synthetic */ BrowserActivity P;
    public final /* synthetic */ InterfaceC0439Ef0 Q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C8929ys(BrowserActivity browserActivity, InterfaceC0439Ef0 interfaceC0439Ef0, int i) {
        super(0);
        this.O = i;
        this.P = browserActivity;
        this.Q = interfaceC0439Ef0;
    }

    @Override // defpackage.InterfaceC0439Ef0
    public final Object a() {
        switch (this.O) {
            case 0:
                BrowserActivity browserActivity = this.P;
                C6986r52 c6986r52 = browserActivity.i0;
                AbstractC5463l0 abstractC5463l0 = c6986r52.h().c;
                c6986r52.clear();
                Iterator<E> it = abstractC5463l0.iterator();
                while (it.hasNext()) {
                    BrowserActivity.s((C8679xs) it.next());
                }
                browserActivity.q("https://www.google.com/", false);
                this.Q.a();
                return C0589Fq2.a;
            default:
                this.P.q("https://www.google.com/", false);
                this.Q.a();
                return C0589Fq2.a;
        }
    }
}
