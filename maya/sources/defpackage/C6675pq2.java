package defpackage;

import android.content.Context;
import android.content.res.Resources;
import com.getmaya.android.R;
import java.util.Arrays;

/* renamed from: pq2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C6675pq2 {
    public final /* synthetic */ int a = 1;
    public final Object b;

    public C6675pq2(Context context) {
        this.b = context;
    }

    public final String a(Object[] objArr, int i) {
        switch (this.a) {
            case 0:
                int length = objArr.length;
                Resources resources = (Resources) this.b;
                return length == 0 ? resources.getString(i) : resources.getString(i, Arrays.copyOf(objArr, objArr.length));
            default:
                return AbstractC8320wQ2.h((Context) this.b, i, Arrays.copyOf(objArr, objArr.length));
        }
    }

    public final String b(Object[] objArr, int i) {
        switch (this.a) {
            case 0:
                int length = objArr.length;
                Resources resources = (Resources) this.b;
                return length == 0 ? resources.getQuantityString(R.plurals.settings_voice_free_used, i) : resources.getQuantityString(R.plurals.settings_voice_free_used, i, Arrays.copyOf(objArr, objArr.length));
            default:
                return AbstractC8320wQ2.g((Context) this.b, R.plurals.settings_voice_free_used, i, Arrays.copyOf(objArr, objArr.length));
        }
    }

    public C6675pq2(Context context, EnumC5425kq2 enumC5425kq2) {
        Object obj = C6425oq2.a;
        this.b = C6425oq2.b(context, enumC5425kq2).getResources();
    }
}
