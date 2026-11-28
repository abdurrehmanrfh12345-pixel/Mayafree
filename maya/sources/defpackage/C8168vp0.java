package defpackage;

import java.io.IOException;
import java.util.List;

/* renamed from: vp0, reason: case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C8168vp0 extends AbstractC5385kg2 {
    public final /* synthetic */ int e = 1;
    public final /* synthetic */ C0063Ap0 f;
    public final /* synthetic */ int g;
    public final /* synthetic */ List h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C8168vp0(String str, C0063Ap0 c0063Ap0, int i, List list) {
        super(str, true);
        this.f = c0063Ap0;
        this.g = i;
        this.h = list;
    }

    @Override // defpackage.AbstractC5385kg2
    public final long a() {
        switch (this.e) {
            case 0:
                this.f.Y.getClass();
                try {
                    this.f.l0.y(this.g, 9);
                    synchronized (this.f) {
                        this.f.n0.remove(Integer.valueOf(this.g));
                    }
                    return -1L;
                } catch (IOException unused) {
                    return -1L;
                }
            default:
                this.f.Y.getClass();
                try {
                    this.f.l0.y(this.g, 9);
                    synchronized (this.f) {
                        this.f.n0.remove(Integer.valueOf(this.g));
                    }
                    return -1L;
                } catch (IOException unused2) {
                    return -1L;
                }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C8168vp0(String str, C0063Ap0 c0063Ap0, int i, List list, boolean z) {
        super(str, true);
        this.f = c0063Ap0;
        this.g = i;
        this.h = list;
    }
}
