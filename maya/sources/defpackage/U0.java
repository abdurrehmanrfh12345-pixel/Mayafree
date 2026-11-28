package defpackage;

import android.accessibilityservice.InputMethod;
import android.hardware.camera2.params.DynamicRangeProfiles;
import android.text.BoringLayout;
import android.text.Layout;
import android.text.TextPaint;
import android.text.TextUtils;
import android.view.inputmethod.EditorBoundsInfo;

/* loaded from: classes.dex */
public abstract /* synthetic */ class U0 {
    public static /* bridge */ /* synthetic */ InputMethod.AccessibilityInputConnection d(Object obj) {
        return (InputMethod.AccessibilityInputConnection) obj;
    }

    public static /* bridge */ /* synthetic */ InputMethod f(Object obj) {
        return (InputMethod) obj;
    }

    public static /* bridge */ /* synthetic */ DynamicRangeProfiles j(Object obj) {
        return (DynamicRangeProfiles) obj;
    }

    public static /* synthetic */ BoringLayout l(CharSequence charSequence, TextPaint textPaint, int i, Layout.Alignment alignment, float f, float f2, BoringLayout.Metrics metrics, boolean z, boolean z2, TextUtils.TruncateAt truncateAt, int i2) {
        return new BoringLayout(charSequence, textPaint, i, alignment, f, f2, metrics, z, truncateAt, i2, z2);
    }

    public static /* synthetic */ EditorBoundsInfo.Builder o() {
        return new EditorBoundsInfo.Builder();
    }
}
