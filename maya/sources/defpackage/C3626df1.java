package defpackage;

import android.os.Bundle;

/* renamed from: df1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C3626df1 implements Comparable {
    public final AbstractC3876ef1 N;
    public final Bundle O;
    public final boolean P;
    public final int Q;
    public final boolean R;

    public C3626df1(AbstractC3876ef1 abstractC3876ef1, Bundle bundle, boolean z, int i, boolean z2) {
        this.N = abstractC3876ef1;
        this.O = bundle;
        this.P = z;
        this.Q = i;
        this.R = z2;
    }

    @Override // java.lang.Comparable
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public final int compareTo(C3626df1 c3626df1) {
        boolean z = c3626df1.P;
        boolean z2 = this.P;
        if (z2 && !z) {
            return 1;
        }
        if (!z2 && z) {
            return -1;
        }
        int i = this.Q - c3626df1.Q;
        if (i > 0) {
            return 1;
        }
        if (i < 0) {
            return -1;
        }
        Bundle bundle = c3626df1.O;
        Bundle bundle2 = this.O;
        if (bundle2 != null && bundle == null) {
            return 1;
        }
        if (bundle2 == null && bundle != null) {
            return -1;
        }
        if (bundle2 != null) {
            int size = bundle2.size() - bundle.size();
            if (size > 0) {
                return 1;
            }
            if (size < 0) {
                return -1;
            }
        }
        boolean z3 = c3626df1.R;
        boolean z4 = this.R;
        if (!z4 || z3) {
            return (z4 || !z3) ? 0 : -1;
        }
        return 1;
    }
}
