package defpackage;

import android.content.res.AssetManager;
import android.os.Build;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.Serializable;
import java.util.concurrent.Executor;

/* loaded from: classes.dex */
public final class IX {
    public final Executor a;
    public final InterfaceC3764eD1 b;
    public final byte[] c;
    public final File d;
    public final String e;
    public boolean f = false;
    public OX[] g;
    public byte[] h;

    public IX(AssetManager assetManager, Executor executor, InterfaceC3764eD1 interfaceC3764eD1, String str, File file) {
        this.a = executor;
        this.b = interfaceC3764eD1;
        this.e = str;
        this.d = file;
        int i = Build.VERSION.SDK_INT;
        byte[] bArr = null;
        if (i <= 34) {
            switch (i) {
                case 26:
                    bArr = MO2.d;
                    break;
                case 27:
                    bArr = MO2.c;
                    break;
                case 28:
                case 29:
                case 30:
                    bArr = MO2.b;
                    break;
                case 31:
                case 32:
                case 33:
                case 34:
                    bArr = MO2.a;
                    break;
            }
        }
        this.c = bArr;
    }

    public final FileInputStream a(AssetManager assetManager, String str) {
        try {
            return assetManager.openFd(str).createInputStream();
        } catch (FileNotFoundException e) {
            String message = e.getMessage();
            if (message != null && message.contains("compressed")) {
                this.b.getClass();
            }
            return null;
        }
    }

    public final void b(int i, Serializable serializable) {
        this.a.execute(new RunnableC0594Fs(this, i, serializable, 6));
    }
}
