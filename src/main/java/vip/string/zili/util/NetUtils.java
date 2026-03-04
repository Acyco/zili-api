package vip.string.zili.util;

import java.net.InetAddress;

/**
 * 网络
 *
 * @author Acyco
 * @create 2026-03-01 05:29
 */
public class NetUtils {
    public static InetAddress getLocalHost() {
        try {
            return InetAddress.getLocalHost();
        } catch (Exception e) {
            return null;
        }
    }
}
