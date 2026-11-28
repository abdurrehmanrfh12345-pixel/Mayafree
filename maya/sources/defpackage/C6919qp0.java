package defpackage;

import java.io.IOException;

/* renamed from: qp0, reason: case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C6919qp0 extends AbstractC5385kg2 {
    public final /* synthetic */ int e;
    public final /* synthetic */ C0063Ap0 f;
    public final /* synthetic */ Object g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C6919qp0(String str, C0063Ap0 c0063Ap0, Object obj, int i) {
        super(str, true);
        this.e = i;
        this.f = c0063Ap0;
        this.g = obj;
    }

    @Override // defpackage.AbstractC5385kg2
    public final long a() {
        switch (this.e) {
            case 0:
                this.f.O.a((C8585xU1) ((UG1) this.g).N);
                return -1L;
            default:
                try {
                    this.f.O.b((C0791Hp0) this.g);
                } catch (IOException e) {
                    C6948qw1 c6948qw1 = C6948qw1.a;
                    C6948qw1 c6948qw12 = C6948qw1.a;
                    String str = "Http2Connection.Listener failure for " + this.f.Q;
                    c6948qw12.getClass();
                    C6948qw1.i(4, str, e);
                    try {
                        ((C0791Hp0) this.g).c(2, e);
                    } catch (IOException unused) {
                    }
                }
                return -1L;
        }
    }
}
