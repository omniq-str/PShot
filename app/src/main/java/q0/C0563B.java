package q0;

import android.os.Debug;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* renamed from: q0.B, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public class C0563B {

    /* renamed from: a, reason: collision with root package name */
    public long f6877a = 0;

    /* renamed from: b, reason: collision with root package name */
    public long f6878b = 0;

    /* renamed from: c, reason: collision with root package name */
    final Pattern f6879c = Pattern.compile("([a-zA-Z]+):\\s*(\\d+)");

    public long[] a() throws IOException {
        long[] jArr = new long[2];
        try {
            Debug.getMemoryInfo(new Debug.MemoryInfo());
            jArr[0] = r2.getTotalPss() / 1024;
            RandomAccessFile randomAccessFile = new RandomAccessFile("/proc/meminfo", "r");
            while (true) {
                String line = randomAccessFile.readLine();
                if (line == null) {
                    break;
                }
                Matcher matcher = this.f6879c.matcher(line);
                if (matcher.find()) {
                    String strGroup = matcher.group(1);
                    String strGroup2 = matcher.group(2);
                    if (strGroup.equalsIgnoreCase("MemTotal")) {
                        jArr[1] = Long.parseLong(strGroup2);
                        break;
                    }
                }
            }
            randomAccessFile.close();
            jArr[1] = jArr[1] / 1024;
        } catch (IOException e2) {
            e2.printStackTrace();
        }
        return jArr;
    }
}
