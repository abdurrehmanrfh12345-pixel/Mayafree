package defpackage;

import android.content.res.ColorStateList;
import android.graphics.Rect;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.RippleDrawable;

/* renamed from: tr2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C7678tr2 extends RippleDrawable {
    public final boolean N;
    public ZK O;
    public Integer P;
    public boolean Q;

    public C7678tr2(boolean z) {
        super(ColorStateList.valueOf(-16777216), null, z ? new ColorDrawable(-1) : null);
        this.N = z;
    }

    @Override // android.graphics.drawable.RippleDrawable, android.graphics.drawable.Drawable
    public final Rect getDirtyBounds() {
        if (!this.N) {
            this.Q = true;
        }
        Rect dirtyBounds = super.getDirtyBounds();
        this.Q = false;
        return dirtyBounds;
    }

    @Override // android.graphics.drawable.RippleDrawable, android.graphics.drawable.LayerDrawable, android.graphics.drawable.Drawable
    public final boolean isProjected() {
        return this.Q;
    }
}
