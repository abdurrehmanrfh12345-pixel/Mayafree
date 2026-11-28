package defpackage;

import android.util.Log;
import java.io.IOException;
import java.io.InputStream;
import java.util.Properties;
import java.util.concurrent.ConcurrentHashMap;

/* loaded from: classes.dex */
public final class AH0 {
    public static final C4275gF2 b = new C4275gF2("LibraryVersion", "");
    public static final AH0 c = new AH0();
    public final ConcurrentHashMap a = new ConcurrentHashMap();

    /* JADX WARN: Removed duplicated region for block: B:18:0x00af  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x00aa A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final String a(String str) {
        String str2;
        InputStream inputStream;
        C4275gF2 c4275gF2 = b;
        AbstractC8082vT2.j(str, "Please provide a valid libraryName");
        ConcurrentHashMap concurrentHashMap = this.a;
        if (concurrentHashMap.containsKey(str)) {
            return (String) concurrentHashMap.get(str);
        }
        Properties properties = new Properties();
        InputStream inputStream2 = null;
        r5 = null;
        r5 = null;
        String str3 = null;
        inputStream2 = null;
        try {
            try {
                inputStream = AH0.class.getResourceAsStream("/" + str + ".properties");
            } catch (IOException unused) {
                str2 = null;
            }
        } catch (Throwable th) {
            th = th;
        }
        try {
            if (inputStream != null) {
                properties.load(inputStream);
                str3 = properties.getProperty("version", null);
                String str4 = str + " version is " + str3;
                if (Log.isLoggable((String) c4275gF2.O, 2)) {
                    c4275gF2.q(str4);
                }
            } else {
                String str5 = "Failed to get app version for libraryName: " + str;
                if (Log.isLoggable((String) c4275gF2.O, 5)) {
                    c4275gF2.q(str5);
                }
            }
        } catch (IOException unused2) {
            String str6 = str3;
            inputStream2 = inputStream;
            str2 = str6;
            String str7 = "Failed to get app version for libraryName: " + str;
            if (Log.isLoggable((String) c4275gF2.O, 6)) {
                c4275gF2.q(str7);
            }
            InputStream inputStream3 = inputStream2;
            str3 = str2;
            inputStream = inputStream3;
            if (inputStream != null) {
            }
            if (str3 == null) {
            }
            concurrentHashMap.put(str, str3);
            return str3;
        } catch (Throwable th2) {
            th = th2;
            inputStream2 = inputStream;
            if (inputStream2 != null) {
                try {
                    inputStream2.close();
                } catch (IOException unused3) {
                }
            }
            throw th;
        }
        if (inputStream != null) {
            try {
                inputStream.close();
            } catch (IOException unused4) {
            }
        }
        if (str3 == null) {
            if (Log.isLoggable((String) c4275gF2.O, 3)) {
                c4275gF2.q(".properties file is dropped during release process. Failure to read app version is expected during Google internal testing where locally-built libraries are used");
            }
            str3 = "UNKNOWN";
        }
        concurrentHashMap.put(str, str3);
        return str3;
    }
}
