package defpackage;

import android.content.res.Resources;
import android.content.res.TypedArray;
import android.hardware.camera2.CameraCharacteristics;
import android.os.Build;
import android.util.AttributeSet;
import android.util.TypedValue;
import java.nio.BufferUnderflowException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import org.xmlpull.v1.XmlPullParser;

/* renamed from: mQ2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC5821mQ2 {
    public static EnumC3958f a(C5739m60 c5739m60) {
        EnumC3958f enumC3958f = EnumC3958f.Q;
        switch (c5739m60.b) {
            case 2:
            case 3:
            case 9:
            case TYPE_UINT32_VALUE:
            case TYPE_ENUM_VALUE:
                return enumC3958f;
            case 4:
            case 5:
            case 6:
            case 7:
                return EnumC3958f.P;
            case 8:
            case 11:
            case 12:
            case 15:
            default:
                return EnumC3958f.S;
            case 10:
                String str = c5739m60.c;
                if (str == null) {
                    str = "";
                }
                String lowerCase = str.toLowerCase(Locale.ROOT);
                return (AbstractC1564Pa2.x(lowerCase, "fully stop", false) || AbstractC1564Pa2.x(lowerCase, "[stop app]", false)) ? EnumC3958f.N : (AbstractC1564Pa2.x(lowerCase, "from pid", false) || AbstractC1564Pa2.x(lowerCase, "[force stop]", false) || AbstractC1564Pa2.x(lowerCase, "remove task", false) || AbstractC1564Pa2.x(lowerCase, "clear data", false)) ? EnumC3958f.O : enumC3958f;
            case 16:
                return EnumC3958f.R;
        }
    }

    public static EnumC0576Fn1 b(String str) {
        EnumC0576Fn1 enumC0576Fn1;
        EnumC0576Fn1[] values = EnumC0576Fn1.values();
        int length = values.length;
        int i = 0;
        while (true) {
            if (i >= length) {
                enumC0576Fn1 = null;
                break;
            }
            enumC0576Fn1 = values[i];
            if (TX2.b(enumC0576Fn1.N, str)) {
                break;
            }
            i++;
        }
        return enumC0576Fn1 == null ? EnumC0576Fn1.S : enumC0576Fn1;
    }

    public static C8155vm c(TypedArray typedArray, XmlPullParser xmlPullParser, Resources.Theme theme, String str, int i) {
        C8155vm c8155vm;
        if (d(xmlPullParser, str)) {
            TypedValue typedValue = new TypedValue();
            typedArray.getValue(i, typedValue);
            int i2 = typedValue.type;
            if (i2 >= 28 && i2 <= 31) {
                return new C8155vm(null, null, typedValue.data);
            }
            try {
                c8155vm = C8155vm.b(typedArray.getResources(), typedArray.getResourceId(i, 0), theme);
            } catch (Exception unused) {
                c8155vm = null;
            }
            if (c8155vm != null) {
                return c8155vm;
            }
        }
        return new C8155vm(null, null, 0);
    }

    public static boolean d(XmlPullParser xmlPullParser, String str) {
        return xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", str) != null;
    }

    public static boolean e(N2 n2) {
        Boolean bool;
        try {
            bool = (Boolean) n2.e(CameraCharacteristics.FLASH_INFO_AVAILABLE);
        } catch (BufferUnderflowException unused) {
            if (MX.a.b(C7862ub0.class) != null) {
                String.format("Device is known to throw an exception while checking flash availability. Flash is not available. [Manufacturer: %s, Model: %s, API Level: %d].", Build.MANUFACTURER, Build.MODEL, Integer.valueOf(Build.VERSION.SDK_INT));
            } else {
                String.format("Exception thrown while checking for flash availability on device not known to throw exceptions during this check. Please file an issue at https://issuetracker.google.com/issues/new?component=618491&template=1257717 with this error message [Manufacturer: %s, Model: %s, API Level: %d].\nFlash is not available.", Build.MANUFACTURER, Build.MODEL, Integer.valueOf(Build.VERSION.SDK_INT));
            }
            bool = Boolean.FALSE;
        }
        if (bool != null) {
            return bool.booleanValue();
        }
        return false;
    }

    public static TypedArray f(Resources resources, Resources.Theme theme, AttributeSet attributeSet, int[] iArr) {
        return theme == null ? resources.obtainAttributes(attributeSet, iArr) : theme.obtainStyledAttributes(attributeSet, iArr, 0, 0);
    }

    public static C5739m60 g(List list, long j) {
        Object obj = null;
        if (list.isEmpty()) {
            return null;
        }
        if (j <= 0) {
            Iterator it = list.iterator();
            if (it.hasNext()) {
                obj = it.next();
                if (it.hasNext()) {
                    long j2 = ((C5739m60) obj).a;
                    do {
                        Object next = it.next();
                        long j3 = ((C5739m60) next).a;
                        if (j2 < j3) {
                            obj = next;
                            j2 = j3;
                        }
                    } while (it.hasNext());
                }
            }
            return (C5739m60) obj;
        }
        ArrayList arrayList = new ArrayList();
        for (Object obj2 : list) {
            if (((C5739m60) obj2).a >= j) {
                arrayList.add(obj2);
            }
        }
        Iterator it2 = arrayList.iterator();
        if (it2.hasNext()) {
            obj = it2.next();
            if (it2.hasNext()) {
                long j4 = ((C5739m60) obj).a;
                do {
                    Object next2 = it2.next();
                    long j5 = ((C5739m60) next2).a;
                    if (j4 > j5) {
                        obj = next2;
                        j4 = j5;
                    }
                } while (it2.hasNext());
            }
        }
        return (C5739m60) obj;
    }
}
