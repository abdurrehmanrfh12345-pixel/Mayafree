package defpackage;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Typeface;
import android.os.Handler;
import android.os.Looper;
import android.util.TypedValue;
import java.io.IOException;
import java.util.WeakHashMap;
import org.xmlpull.v1.XmlPullParserException;

/* renamed from: yK1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC8795yK1 {
    public static final ThreadLocal a = new ThreadLocal();
    public static final WeakHashMap b = new WeakHashMap(0);
    public static final Object c = new Object();

    public static Typeface a(Context context, int i) {
        if (context.isRestricted()) {
            return null;
        }
        return b(context, i, new TypedValue(), 0, null, false);
    }

    public static Typeface b(Context context, int i, TypedValue typedValue, int i2, HX2 hx2, boolean z) {
        Resources resources = context.getResources();
        resources.getValue(i, typedValue, true);
        CharSequence charSequence = typedValue.string;
        if (charSequence == null) {
            throw new Resources.NotFoundException("Resource \"" + resources.getResourceName(i) + "\" (" + Integer.toHexString(i) + ") is not a Font: " + typedValue);
        }
        String charSequence2 = charSequence.toString();
        Typeface typeface = null;
        if (charSequence2.startsWith("res/")) {
            int i3 = typedValue.assetCookie;
            C0899Iq0 c0899Iq0 = AbstractC1624Pp2.b;
            Typeface typeface2 = (Typeface) c0899Iq0.a(AbstractC1624Pp2.b(resources, i, charSequence2, i3, i2));
            if (typeface2 != null) {
                if (hx2 != null) {
                    new Handler(Looper.getMainLooper()).post(new RunnableC4731i40(23, hx2, typeface2));
                }
                typeface = typeface2;
            } else {
                try {
                    if (charSequence2.toLowerCase().endsWith(".xml")) {
                        InterfaceC1782Rd0 d = AbstractC3571dR2.d(resources.getXml(i), resources);
                        if (d != null) {
                            typeface = AbstractC1624Pp2.a(context, d, resources, i, charSequence2, typedValue.assetCookie, i2, hx2, z);
                        } else if (hx2 != null) {
                            hx2.a(-3);
                        }
                    } else {
                        int i4 = typedValue.assetCookie;
                        Typeface g = AbstractC1624Pp2.a.g(context, resources, i, charSequence2, i2);
                        if (g != null) {
                            c0899Iq0.c(AbstractC1624Pp2.b(resources, i, charSequence2, i4, i2), g);
                        }
                        if (hx2 != null) {
                            if (g != null) {
                                new Handler(Looper.getMainLooper()).post(new RunnableC4731i40(23, hx2, g));
                            } else {
                                hx2.a(-3);
                            }
                        }
                        typeface = g;
                    }
                } catch (IOException | XmlPullParserException unused) {
                    if (hx2 != null) {
                        hx2.a(-3);
                    }
                }
            }
        } else if (hx2 != null) {
            hx2.a(-3);
        }
        if (typeface != null || hx2 != null) {
            return typeface;
        }
        throw new Resources.NotFoundException("Font resource ID #0x" + Integer.toHexString(i) + " could not be retrieved.");
    }
}
