package defpackage;

import android.content.ContentResolver;
import android.content.Context;
import android.net.Uri;
import android.os.Looper;
import android.provider.Settings;
import android.view.View;
import com.getmaya.android.R;
import java.util.LinkedHashMap;

/* renamed from: zE2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC9022zE2 {
    public static final LinkedHashMap a = new LinkedHashMap();

    public static final K92 a(Context context) {
        K92 k92;
        LinkedHashMap linkedHashMap = a;
        synchronized (linkedHashMap) {
            try {
                Object obj = linkedHashMap.get(context);
                if (obj == null) {
                    ContentResolver contentResolver = context.getContentResolver();
                    Uri uriFor = Settings.Global.getUriFor("animator_duration_scale");
                    C4181ft a2 = AbstractC5607lZ2.a(-1, 0, 6);
                    C1774Rb0 c1774Rb0 = new C1774Rb0(new C8772yE2(contentResolver, uriFor, new C4332gU(a2, DT2.b(Looper.getMainLooper())), a2, context, null), 1);
                    C2192Vb2 a3 = AbstractC5565lP0.a();
                    RV rv = AbstractC7349sY.a;
                    obj = AbstractC7070rQ2.m(c1774Rb0, new AS(AbstractC6588pV.c(a3, AbstractC5315kP0.a)), new H92(0L, Long.MAX_VALUE), Float.valueOf(Settings.Global.getFloat(context.getContentResolver(), "animator_duration_scale", 1.0f)));
                    linkedHashMap.put(context, obj);
                }
                k92 = (K92) obj;
            } catch (Throwable th) {
                throw th;
            }
        }
        return k92;
    }

    public static final VO b(View view) {
        Object tag = view.getTag(R.id.androidx_compose_ui_view_composition_context);
        if (tag instanceof VO) {
            return (VO) tag;
        }
        return null;
    }
}
