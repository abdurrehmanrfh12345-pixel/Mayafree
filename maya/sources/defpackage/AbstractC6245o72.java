package defpackage;

import android.content.Context;
import android.content.res.AssetFileDescriptor;
import java.io.FileInputStream;
import java.nio.MappedByteBuffer;
import java.nio.channels.FileChannel;
import org.tensorflow.lite.Interpreter;

/* renamed from: o72, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC6245o72 {
    public static C1905Si a(Context context) {
        AssetFileDescriptor openFd = context.getAssets().openFd("hasi/yamnet.tflite");
        try {
            FileInputStream fileInputStream = new FileInputStream(openFd.getFileDescriptor());
            try {
                MappedByteBuffer map = fileInputStream.getChannel().map(FileChannel.MapMode.READ_ONLY, openFd.getStartOffset(), openFd.getDeclaredLength());
                PZ2.s(fileInputStream, null);
                PZ2.s(openFd, null);
                Interpreter interpreter = new Interpreter(map, C8363wb1.a.d(1));
                try {
                    return new C1905Si(interpreter);
                } catch (Throwable th) {
                    interpreter.close();
                    throw th;
                }
            } finally {
            }
        } catch (Throwable th2) {
            try {
                throw th2;
            } catch (Throwable th3) {
                PZ2.s(openFd, th2);
                throw th3;
            }
        }
    }
}
