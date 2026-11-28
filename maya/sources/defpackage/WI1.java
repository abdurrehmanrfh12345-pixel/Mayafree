package defpackage;

import android.graphics.RenderNode;
import android.icu.text.Transliterator;
import android.view.WindowInsets;

/* loaded from: classes.dex */
public abstract /* synthetic */ class WI1 {
    public static /* synthetic */ RenderNode c() {
        return new RenderNode("Compose");
    }

    public static /* bridge */ /* synthetic */ Transliterator e(Object obj) {
        return (Transliterator) obj;
    }

    public static /* synthetic */ WindowInsets.Builder f() {
        return new WindowInsets.Builder();
    }

    public static /* synthetic */ WindowInsets.Builder g(WindowInsets windowInsets) {
        return new WindowInsets.Builder(windowInsets);
    }
}
