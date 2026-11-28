package defpackage;

import android.text.SegmentFinder;

/* renamed from: ee, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C3870ee extends SegmentFinder {
    public final /* synthetic */ HR1 a;

    public C3870ee(HR1 hr1) {
        this.a = hr1;
    }

    public final int nextEndBoundary(int i) {
        return this.a.d(i);
    }

    public final int nextStartBoundary(int i) {
        return this.a.f(i);
    }

    public final int previousEndBoundary(int i) {
        return this.a.h(i);
    }

    public final int previousStartBoundary(int i) {
        return this.a.b(i);
    }
}
