package defpackage;

import android.text.StaticLayout;
import android.widget.TextView;

/* renamed from: xf, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC8627xf {
    public abstract void a(StaticLayout.Builder builder, TextView textView);

    public boolean b(TextView textView) {
        return ((Boolean) C8877yf.e(textView, "getHorizontallyScrolling", Boolean.FALSE)).booleanValue();
    }
}
