package top.year21.computerstore.config;

import lombok.Data;
import org.springframework.stereotype.Component;

/**
 * 支付宝沙箱支付配置类
 * <p>
 * 注意：以下 appId / 私钥 / 公钥 均为占位符，需要替换成你自己在
 * 支付宝开放平台（https://open.alipay.com/）申请的沙箱应用密钥。
 */
@Data
@Component
public class AlipayConfig {
    //你自己的沙箱 appId
    public static String appId = "";

    //应用私钥（你自己的沙箱应用生成的私钥）
    public static String appPrivateKey = "";

    //支付宝公钥（沙箱环境提供的支付宝公钥）
    public static String alipayPublicKey = "";

    //异步回调地址（本地开发需用 natapp 等内网穿透替换为公网地址）
    public static String notifyUrl = "http://localhost:8080/alipay/notifyNotice";

    //同步回调地址（同上，本地开发需替换为公网地址）
    public static String returnUrl = "http://localhost:8080/alipay/returnNotice";

    //签名方式，推荐 RSA2
    public static String signType = "RSA2";

    //使用的编码格式
    public static String charset = "utf-8";

    //支付宝沙箱网关
    public static String gatewayUrl = "https://openapi.alipaydev.com/gateway.do";
}
