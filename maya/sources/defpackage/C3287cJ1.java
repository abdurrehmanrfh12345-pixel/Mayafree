package defpackage;

import android.view.RenderNode;

/* renamed from: cJ1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C3287cJ1 {
    public static final C3287cJ1 a = new Object();

    public final int a(RenderNode renderNode) {
        return renderNode.getAmbientShadowColor();
    }

    public final int b(RenderNode renderNode) {
        return renderNode.getSpotShadowColor();
    }

    public final void c(RenderNode renderNode, int i) {
        renderNode.setAmbientShadowColor(i);
    }

    public final void d(RenderNode renderNode, int i) {
        renderNode.setSpotShadowColor(i);
    }
}
