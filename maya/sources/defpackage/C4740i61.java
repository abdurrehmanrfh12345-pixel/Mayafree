package defpackage;

import android.content.Context;
import android.opengl.GLSurfaceView;
import android.view.SurfaceHolder;

/* renamed from: i61, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C4740i61 extends GLSurfaceView {
    public final /* synthetic */ E61 N;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4740i61(E61 e61, Context context) {
        super(context);
        this.N = e61;
    }

    public final void a() {
        onDetachedFromWindow();
    }

    @Override // android.view.SurfaceView
    public final SurfaceHolder getHolder() {
        return this.N.getSurfaceHolder();
    }
}
