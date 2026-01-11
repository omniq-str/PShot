package q0;

import java.io.IOException;
import java.io.RandomAccessFile;
import java.util.Date;

/* renamed from: q0.h, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC0571h {

    /* renamed from: a, reason: collision with root package name */
    static double f7114a;

    /* renamed from: b, reason: collision with root package name */
    static double f7115b;

    /* renamed from: c, reason: collision with root package name */
    static double f7116c;

    /* renamed from: d, reason: collision with root package name */
    static Date f7117d = new Date();

    private static long a(String str) {
        try {
            String[] strArrSplit = str.split(" +");
            double d2 = Long.parseLong(strArrSplit[13]) + Long.parseLong(strArrSplit[14]) + Long.parseLong(strArrSplit[15]) + Long.parseLong(strArrSplit[16]);
            double time = ((d2 - f7114a) * 10.0d) / (((new Date().getTime() - f7117d.getTime()) / 1000.0d) * 100.0d);
            f7116c = f7115b;
            f7115b = time;
            f7114a = d2;
            f7117d = new Date();
            return Math.min(Math.round((((time + f7115b) + f7116c) / 3.0d) * 1.1d), 100L);
        } catch (Exception e2) {
            e2.printStackTrace();
            return 0L;
        }
    }

    public static int b() throws IOException {
        try {
            String line = new RandomAccessFile("/proc/self/stat", "r").readLine();
            if (line.contains("proshot2")) {
                return (int) a(line);
            }
            return 0;
        } catch (Exception unused) {
            return 0;
        }
    }
}
