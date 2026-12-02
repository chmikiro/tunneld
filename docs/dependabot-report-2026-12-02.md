# Tunnel’d Dependabot Alert Report

- **Repository:** [chmikiro/tunneld](https://github.com/chmikiro/tunneld)
- **Local project:** `/root/tunneld`
- **Local commit inspected:** `48658e6e027f0d137fce86c7af31966034b0338e`
- **GitHub API snapshot:** 2026-12-02 09:40:57 +01:00
- **Scope:** Dependabot alerts only; no source changes, remediation, Git push, or reachability analysis was performed.

## Executive summary

GitHub returned **56 alerts, all open**. The affected manifest is `settings.gradle.kts`; all packages are in the Maven ecosystem.

| Severity | Open alerts |
|---|---:|
| Critical | 3 |
| High | 25 |
| Medium | 26 |
| Low | 2 |
| **Total** | **56** |

**Dependency relationship:** 3 direct and 53 transitive alerts across 15 packages.

Most alerts affect transitive build-tool dependencies. Their presence in this report does **not** establish that the vulnerable code is packaged in the Android app or exploitable at runtime. Conversely, build-time vulnerabilities still matter because they can affect developer machines, CI, and artifact integrity.

## Priority actions

1. **Upgrade the Gradle wrapper from 8.14.3 to at least 8.14.4.** This directly addresses alerts #57 and #58 concerning repository disabling and exposure to malicious artifacts.
2. **Trace and upgrade the parent dependencies that bring in Netty and Bouncy Castle.** Netty accounts for the largest alert cluster, including critical alert #51; Bouncy Castle includes critical alerts #37 and #52. Prefer compatible parent/plugin upgrades over blind version constraints.
3. **Review the Kotlin Gradle plugin advisory (#48).** The first patched version reported by GitHub is `2.4.20-Beta1`; the project currently uses `2.2.10`. Evaluate compatibility and release status before upgrading, especially because this is a pre-release identifier.
4. **Regenerate the dependency graph after upgrades and re-check Dependabot.** Verify a clean build and tests, then confirm which alerts close. Do not assume that forcing individual transitive versions is safe.

## Direct dependency alerts

| Alert | Severity | Package | Declared/affected version | First patched | Advisory |
|---:|---|---|---|---|---|
| [#48](https://github.com/chmikiro/tunneld/security/dependabot/48) | Medium | `org.jetbrains.kotlin:kotlin-gradle-plugin` | `= 2.2.10` | `2.4.20-Beta1` | [GHSA-r937-wjx7-w2jp](https://github.com/advisories/GHSA-r937-wjx7-w2jp) |
| [#57](https://github.com/chmikiro/tunneld/security/dependabot/57) | High | `org.gradle:gradle-core` | `= 8.14.3` | `8.14.4` | [GHSA-w78c-w6vf-rw82](https://github.com/advisories/GHSA-w78c-w6vf-rw82) |
| [#58](https://github.com/chmikiro/tunneld/security/dependabot/58) | High | `org.gradle:gradle-core` | `= 8.14.3` | `8.14.4` | [GHSA-mqwm-5m85-gmcv](https://github.com/advisories/GHSA-mqwm-5m85-gmcv) |

## Package summary and minimum patched versions

The version below is the highest `first_patched_version` among the currently open alerts for that package. It is a remediation target derived from the advisories, **not** a compatibility-tested recommendation.

| Package | Alerts | Highest severity | Minimum version covering these alerts |
|---|---:|---|---|
| `io.netty:netty-handler` | 7 | Critical | `4.1.137.Final` |
| `org.bouncycastle:bcprov-jdk18on` | 5 | Critical | `1.85` |
| `io.netty:netty-codec-http` | 19 | High | `4.1.137.Final` |
| `io.netty:netty-codec-http2` | 9 | High | `4.1.136.Final` |
| `io.netty:netty-codec` | 3 | High | `4.1.136.Final` |
| `org.gradle:gradle-core` | 2 | High | `8.14.4` |
| `com.google.protobuf:protobuf-java` | 1 | High | `3.25.5` |
| `com.google.protobuf:protobuf-kotlin` | 1 | High | `3.25.5` |
| `org.bitbucket.b_c:jose4j` | 1 | High | `0.9.6` |
| `org.jdom:jdom2` | 1 | High | `2.0.6.1` |
| `io.netty:netty-common` | 2 | Medium | `4.1.118.Final` |
| `org.apache.commons:commons-compress` | 2 | Medium | `1.26.0` |
| `org.bouncycastle:bcpkix-jdk18on` | 1 | Medium | `1.84` |
| `org.jetbrains.kotlin:kotlin-gradle-plugin` | 1 | Medium | `2.4.20-Beta1` |
| `io.netty:netty-handler-proxy` | 1 | Low | `4.1.133.Final` |

## All open alerts

Sorted by severity, then alert number. `Patched` is GitHub’s first patched version, not a verified upgrade path.

### Critical (3)

| Alert | Package | Relationship | Vulnerable range | Patched | Advisory / CVE | Summary |
|---:|---|---|---|---|---|---|
| [#37](https://github.com/chmikiro/tunneld/security/dependabot/37) | `org.bouncycastle:bcprov-jdk18on` | Transitive | `>= 1.59, <= 1.80.1` | `1.80.2` | [GHSA-574f-3g2m-x479](https://github.com/advisories/GHSA-574f-3g2m-x479) / CVE-2025-14813 | Bouncy Castle for Java GOST 28147 CTR mode reuses keystream after 255 blocks |
| [#51](https://github.com/chmikiro/tunneld/security/dependabot/51) | `io.netty:netty-handler` | Transitive | `<= 4.1.136.Final` | `4.1.137.Final` | [GHSA-c4c3-7fpv-j4q5](https://github.com/advisories/GHSA-c4c3-7fpv-j4q5) / CVE-2026-75595 | Netty: SNI Routing Bypass via Fragmented TLS ClientHello Causing Fallback to Default SslContext |
| [#52](https://github.com/chmikiro/tunneld/security/dependabot/52) | `org.bouncycastle:bcprov-jdk18on` | Transitive | `< 1.85` | `1.85` | [GHSA-9pwp-9qqc-pr26](https://github.com/advisories/GHSA-9pwp-9qqc-pr26) / CVE-2026-8763 | Bouncy Castle: Name Constraints bypass via trailing dot in rfc822Name and URI |

### High (25)

| Alert | Package | Relationship | Vulnerable range | Patched | Advisory / CVE | Summary |
|---:|---|---|---|---|---|---|
| [#2](https://github.com/chmikiro/tunneld/security/dependabot/2) | `io.netty:netty-codec-http2` | Transitive | `< 4.1.100.Final` | `4.1.100.Final` | [GHSA-xpw8-rcwv-8f8p](https://github.com/advisories/GHSA-xpw8-rcwv-8f8p) | io.netty:netty-codec-http2 vulnerable to HTTP/2 Rapid Reset Attack |
| [#6](https://github.com/chmikiro/tunneld/security/dependabot/6) | `com.google.protobuf:protobuf-java` | Transitive | `< 3.25.5` | `3.25.5` | [GHSA-735f-pc8j-v9w8](https://github.com/advisories/GHSA-735f-pc8j-v9w8) / CVE-2024-7254 | protobuf-java has potential Denial of Service issue |
| [#7](https://github.com/chmikiro/tunneld/security/dependabot/7) | `com.google.protobuf:protobuf-kotlin` | Transitive | `< 3.25.5` | `3.25.5` | [GHSA-735f-pc8j-v9w8](https://github.com/advisories/GHSA-735f-pc8j-v9w8) / CVE-2024-7254 | protobuf-java has potential Denial of Service issue |
| [#8](https://github.com/chmikiro/tunneld/security/dependabot/8) | `io.netty:netty-handler` | Transitive | `>= 4.1.91.Final, <= 4.1.117.Final` | `4.1.118.Final` | [GHSA-4g8c-wm8x-jfhw](https://github.com/advisories/GHSA-4g8c-wm8x-jfhw) / CVE-2025-24970 | SslHandler doesn't correctly validate packets which can lead to native crash when using native SSLEngine |
| [#11](https://github.com/chmikiro/tunneld/security/dependabot/11) | `io.netty:netty-codec-http2` | Transitive | `<= 4.1.123.Final` | `4.1.124.Final` | [GHSA-prj3-ccx8-p6x4](https://github.com/advisories/GHSA-prj3-ccx8-p6x4) / CVE-2025-55163 | Netty affected by MadeYouReset HTTP/2 DDoS vulnerability |
| [#14](https://github.com/chmikiro/tunneld/security/dependabot/14) | `org.jdom:jdom2` | Transitive | `< 2.0.6.1` | `2.0.6.1` | [GHSA-2363-cqg2-863c](https://github.com/advisories/GHSA-2363-cqg2-863c) / CVE-2021-33813 | XML External Entity (XXE) Injection in JDOM |
| [#16](https://github.com/chmikiro/tunneld/security/dependabot/16) | `org.bitbucket.b_c:jose4j` | Transitive | `< 0.9.6` | `0.9.6` | [GHSA-3677-xxcr-wjqv](https://github.com/advisories/GHSA-3677-xxcr-wjqv) / CVE-2024-29371 | jose4j is vulnerable to DoS via compressed JWE content |
| [#17](https://github.com/chmikiro/tunneld/security/dependabot/17) | `io.netty:netty-codec-http` | Transitive | `< 4.1.132.Final` | `4.1.132.Final` | [GHSA-pwqr-wmgm-9rr8](https://github.com/advisories/GHSA-pwqr-wmgm-9rr8) / CVE-2026-33870 | Netty: HTTP Request Smuggling via Chunked Extension Quoted-String Parsing |
| [#18](https://github.com/chmikiro/tunneld/security/dependabot/18) | `io.netty:netty-codec-http2` | Transitive | `< 4.1.132.Final` | `4.1.132.Final` | [GHSA-w9fj-cfpg-grvv](https://github.com/advisories/GHSA-w9fj-cfpg-grvv) / CVE-2026-33871 | Netty HTTP/2 CONTINUATION Frame Flood DoS via Zero-Byte Frame Bypass |
| [#25](https://github.com/chmikiro/tunneld/security/dependabot/25) | `io.netty:netty-codec` | Transitive | `<= 4.1.132.Final` | `4.1.133.Final` | [GHSA-mj4r-2hfc-f8p6](https://github.com/advisories/GHSA-mj4r-2hfc-f8p6) / CVE-2026-42583 | Netty Lz4FrameDecoder is vulnerable to resource exhaustion |
| [#26](https://github.com/chmikiro/tunneld/security/dependabot/26) | `io.netty:netty-codec-http` | Transitive | `<= 4.1.132.Final` | `4.1.133.Final` | [GHSA-57rv-r2g8-2cj3](https://github.com/advisories/GHSA-57rv-r2g8-2cj3) / CVE-2026-42584 | Netty has HttpClientCodec response desynchronization |
| [#28](https://github.com/chmikiro/tunneld/security/dependabot/28) | `io.netty:netty-codec-http` | Transitive | `<= 4.1.132.Final` | `4.1.133.Final` | [GHSA-f6hv-jmp6-3vwv](https://github.com/advisories/GHSA-f6hv-jmp6-3vwv) / CVE-2026-42587 | Netty: HttpContentDecompressor maxAllocation bypass when Content-Encoding set to br/zstd/snappy leads to decompression bomb DoS |
| [#29](https://github.com/chmikiro/tunneld/security/dependabot/29) | `io.netty:netty-codec-http2` | Transitive | `<= 4.1.132.Final` | `4.1.133.Final` | [GHSA-f6hv-jmp6-3vwv](https://github.com/advisories/GHSA-f6hv-jmp6-3vwv) / CVE-2026-42587 | Netty: HttpContentDecompressor maxAllocation bypass when Content-Encoding set to br/zstd/snappy leads to decompression bomb DoS |
| [#30](https://github.com/chmikiro/tunneld/security/dependabot/30) | `io.netty:netty-handler` | Transitive | `<= 4.1.134.Final` | `4.1.135.Final` | [GHSA-3qp7-7mw8-wx86](https://github.com/advisories/GHSA-3qp7-7mw8-wx86) / CVE-2026-44249 | Netty has an IPv6 Subnet Filter Bypass via Incorrect Comparator Masking |
| [#31](https://github.com/chmikiro/tunneld/security/dependabot/31) | `io.netty:netty-handler` | Transitive | `<= 4.1.134.Final` | `4.1.135.Final` | [GHSA-x4gw-5cx5-pgmh](https://github.com/advisories/GHSA-x4gw-5cx5-pgmh) / CVE-2026-45416 | Netty: SNI handler pre-allocates up to 16 MiB from nine attacker bytes |
| [#34](https://github.com/chmikiro/tunneld/security/dependabot/34) | `io.netty:netty-handler` | Transitive | `<= 4.1.134.Final` | `4.1.135.Final` | [GHSA-c653-97m9-rcg9](https://github.com/advisories/GHSA-c653-97m9-rcg9) / CVE-2026-50010 | Netty: Wrapping plain trust manager silently disables hostname verification |
| [#38](https://github.com/chmikiro/tunneld/security/dependabot/38) | `io.netty:netty-codec-http` | Transitive | `>= 4.1.0.Final, <= 4.1.135.Final` | `4.1.136.Final` | [GHSA-6jqx-86gh-f27w](https://github.com/advisories/GHSA-6jqx-86gh-f27w) / CVE-2026-55831 | Netty SPDY SETTINGS frame count materializes unbounded settings map |
| [#39](https://github.com/chmikiro/tunneld/security/dependabot/39) | `io.netty:netty-codec-http` | Transitive | `>= 4.1.0.Final, <= 4.1.135.Final` | `4.1.136.Final` | [GHSA-mvh2-crg5-v77c](https://github.com/advisories/GHSA-mvh2-crg5-v77c) / CVE-2026-55833 | Netty SPDY zlib header block continues decoded expansion after maxHeaderSize truncation |
| [#40](https://github.com/chmikiro/tunneld/security/dependabot/40) | `io.netty:netty-codec-http` | Transitive | `>= 4.1.0.Final, <= 4.1.135.Final` | `4.1.136.Final` | [GHSA-jppx-w49h-x2qq](https://github.com/advisories/GHSA-jppx-w49h-x2qq) / CVE-2026-56745 | Netty: [SpdyHttpDecoder] ByteBuf Reference Leak on RST_STREAM Leads to Native Memory Exhaustion |
| [#45](https://github.com/chmikiro/tunneld/security/dependabot/45) | `io.netty:netty-codec` | Transitive | `< 4.1.136.Final` | `4.1.136.Final` | [GHSA-558v-64gr-wgg4](https://github.com/advisories/GHSA-558v-64gr-wgg4) / CVE-2026-59901 | Netty: [Bzip2Decoder] Infinite Loop in RLE State Machine Leads to Event-Loop Thread Hang |
| [#47](https://github.com/chmikiro/tunneld/security/dependabot/47) | `io.netty:netty-codec-http2` | Transitive | `>= 4.1.0.Final, <= 4.1.135.Final` | `4.1.136.Final` | [GHSA-93wv-jw9v-4972](https://github.com/advisories/GHSA-93wv-jw9v-4972) / CVE-2026-56819 | Netty: HTTP/2 decompression leaks ByteBuf reference count when the decompressor channel is already closed (Direct memory leak / OOM DoS) |
| [#53](https://github.com/chmikiro/tunneld/security/dependabot/53) | `org.bouncycastle:bcprov-jdk18on` | Transitive | `< 1.85` | `1.85` | [GHSA-qp49-qgx5-5m26](https://github.com/advisories/GHSA-qp49-qgx5-5m26) / CVE-2026-13506 | Bouncy Castle: Lazy ASN.1 sequence forcing resets nesting-depth guard |
| [#55](https://github.com/chmikiro/tunneld/security/dependabot/55) | `org.bouncycastle:bcprov-jdk18on` | Transitive | `>= 1.71, < 1.80.2` | `1.80.2` | [GHSA-p93r-85wp-75v3](https://github.com/advisories/GHSA-p93r-85wp-75v3) / CVE-2026-5598 | Bouncy Castle Has Covert Timing Channel Vulnerability |
| [#57](https://github.com/chmikiro/tunneld/security/dependabot/57) | `org.gradle:gradle-core` | Direct | `< 8.14.4` | `8.14.4` | [GHSA-w78c-w6vf-rw82](https://github.com/advisories/GHSA-w78c-w6vf-rw82) / CVE-2026-22816 | Gradle causes Failure to disable repositories can expose builds to malicious artifacts |
| [#58](https://github.com/chmikiro/tunneld/security/dependabot/58) | `org.gradle:gradle-core` | Direct | `< 8.14.4` | `8.14.4` | [GHSA-mqwm-5m85-gmcv](https://github.com/advisories/GHSA-mqwm-5m85-gmcv) / CVE-2026-22865 | Gradle causes failure to disable repositories exposing builds to malicious artifacts |

### Medium (26)

| Alert | Package | Relationship | Vulnerable range | Patched | Advisory / CVE | Summary |
|---:|---|---|---|---|---|---|
| [#1](https://github.com/chmikiro/tunneld/security/dependabot/1) | `io.netty:netty-handler` | Transitive | `< 4.1.94.Final` | `4.1.94.Final` | [GHSA-6mjq-h674-j845](https://github.com/advisories/GHSA-6mjq-h674-j845) / CVE-2023-34462 | netty-handler SniHandler 16MB allocation |
| [#3](https://github.com/chmikiro/tunneld/security/dependabot/3) | `org.apache.commons:commons-compress` | Transitive | `>= 1.21, < 1.26.0` | `1.26.0` | [GHSA-4265-ccf5-phj5](https://github.com/advisories/GHSA-4265-ccf5-phj5) / CVE-2024-26308 | Apache Commons Compress: OutOfMemoryError unpacking broken Pack200 file |
| [#4](https://github.com/chmikiro/tunneld/security/dependabot/4) | `org.apache.commons:commons-compress` | Transitive | `>= 1.3, < 1.26.0` | `1.26.0` | [GHSA-4g9r-vxhx-9pgx](https://github.com/advisories/GHSA-4g9r-vxhx-9pgx) / CVE-2024-25710 | Apache Commons Compress: Denial of service caused by an infinite loop for a corrupted DUMP file |
| [#5](https://github.com/chmikiro/tunneld/security/dependabot/5) | `io.netty:netty-codec-http` | Transitive | `< 4.1.108.Final` | `4.1.108.Final` | [GHSA-5jpm-x58v-624v](https://github.com/advisories/GHSA-5jpm-x58v-624v) / CVE-2024-29025 | Netty's HttpPostRequestDecoder can OOM |
| [#9](https://github.com/chmikiro/tunneld/security/dependabot/9) | `io.netty:netty-common` | Transitive | `<= 4.1.114.Final` | `4.1.115.Final` | [GHSA-xq3w-v528-46rv](https://github.com/advisories/GHSA-xq3w-v528-46rv) / CVE-2024-47535 | Denial of Service attack on windows app using netty |
| [#10](https://github.com/chmikiro/tunneld/security/dependabot/10) | `io.netty:netty-common` | Transitive | `< 4.1.118.Final` | `4.1.118.Final` | [GHSA-389x-839f-4rhx](https://github.com/advisories/GHSA-389x-839f-4rhx) / CVE-2025-25193 | Denial of Service attack on windows app using Netty |
| [#12](https://github.com/chmikiro/tunneld/security/dependabot/12) | `io.netty:netty-codec` | Transitive | `< 4.1.125.Final` | `4.1.125.Final` | [GHSA-3p8m-j85q-pgmj](https://github.com/advisories/GHSA-3p8m-j85q-pgmj) / CVE-2025-58057 | Netty's decoders vulnerable to DoS via zip bomb style attack |
| [#15](https://github.com/chmikiro/tunneld/security/dependabot/15) | `io.netty:netty-codec-http` | Transitive | `< 4.1.129.Final` | `4.1.129.Final` | [GHSA-84h7-rjj3-6jx4](https://github.com/advisories/GHSA-84h7-rjj3-6jx4) / CVE-2025-67735 | Netty has a CRLF Injection vulnerability in io.netty.handler.codec.http.HttpRequestEncoder |
| [#19](https://github.com/chmikiro/tunneld/security/dependabot/19) | `org.bouncycastle:bcpkix-jdk18on` | Transitive | `>= 1.49, < 1.84` | `1.84` | [GHSA-wg6q-6289-32hp](https://github.com/advisories/GHSA-wg6q-6289-32hp) / CVE-2026-5588 | Bouncy Castle Crypto Package For Java: Use of a Broken or Risky Cryptographic Algorithm vulnerability in bcpkix modules |
| [#21](https://github.com/chmikiro/tunneld/security/dependabot/21) | `io.netty:netty-codec-http` | Transitive | `<= 4.1.132.Final` | `4.1.133.Final` | [GHSA-v8h7-rr48-vmmv](https://github.com/advisories/GHSA-v8h7-rr48-vmmv) / CVE-2026-41417 | Netty: Start-Line Injection in DefaultHttpRequest.setUri() Allows HTTP Request Smuggling and RTSP Request Injection |
| [#23](https://github.com/chmikiro/tunneld/security/dependabot/23) | `io.netty:netty-codec-http` | Transitive | `<= 4.1.132.Final` | `4.1.133.Final` | [GHSA-m4cv-j2px-7723](https://github.com/advisories/GHSA-m4cv-j2px-7723) / CVE-2026-42580 | Netty vulnerable to HTTP Request Smuggling due to incorrect chunk size parsing |
| [#24](https://github.com/chmikiro/tunneld/security/dependabot/24) | `io.netty:netty-codec-http` | Transitive | `<= 4.1.132.Final` | `4.1.133.Final` | [GHSA-xxqh-mfjm-7mv9](https://github.com/advisories/GHSA-xxqh-mfjm-7mv9) / CVE-2026-42581 | Netty HTTP/1.0 TE+CL Coexistence Bypasses Smuggling Sanitization |
| [#27](https://github.com/chmikiro/tunneld/security/dependabot/27) | `io.netty:netty-codec-http` | Transitive | `<= 4.1.132.Final` | `4.1.133.Final` | [GHSA-38f8-5428-x5cv](https://github.com/advisories/GHSA-38f8-5428-x5cv) / CVE-2026-42585 | Netty vulnerable to HTTP Request Smuggling due to malformed Transfer-Encoding |
| [#32](https://github.com/chmikiro/tunneld/security/dependabot/32) | `io.netty:netty-codec-http2` | Transitive | `<= 4.1.134.Final` | `4.1.135.Final` | [GHSA-5x3r-wrvg-rp6q](https://github.com/advisories/GHSA-5x3r-wrvg-rp6q) / CVE-2026-47244 | Netty HTTP/2: Advertised MAX_CONCURRENT_STREAMS are not enforced |
| [#33](https://github.com/chmikiro/tunneld/security/dependabot/33) | `io.netty:netty-codec-http2` | Transitive | `<= 4.1.134.Final` | `4.1.135.Final` | [GHSA-c2gf-v879-257j](https://github.com/advisories/GHSA-c2gf-v879-257j) / CVE-2026-48043 | netty-codec-http2: ByteBuf Reference-Count Leak in DelegatingDecompressorFrameListener Leads to Memory Exhaustion |
| [#35](https://github.com/chmikiro/tunneld/security/dependabot/35) | `io.netty:netty-codec-http` | Transitive | `<= 4.1.134.Final` | `4.1.135.Final` | [GHSA-hvcg-qmg6-jm4c](https://github.com/advisories/GHSA-hvcg-qmg6-jm4c) / CVE-2026-50020 | Netty: HttpObjectDecoder skips arbitrary initial control characters when only initial CRLF characters are permitted |
| [#36](https://github.com/chmikiro/tunneld/security/dependabot/36) | `io.netty:netty-codec-http2` | Transitive | `<= 4.1.134.Final` | `4.1.135.Final` | [GHSA-563q-j3cm-6jxm](https://github.com/advisories/GHSA-563q-j3cm-6jxm) / CVE-2026-50560 | Netty susceptible to HTTP/2 Reset Attack with different on-the-wire signature |
| [#41](https://github.com/chmikiro/tunneld/security/dependabot/41) | `io.netty:netty-codec-http` | Transitive | `< 4.1.136.Final` | `4.1.136.Final` | [GHSA-6cqp-g7gg-8hr5](https://github.com/advisories/GHSA-6cqp-g7gg-8hr5) / CVE-2026-56746 | Netty: Security Control Bypass via CORS Short-Circuit Failure |
| [#42](https://github.com/chmikiro/tunneld/security/dependabot/42) | `io.netty:netty-codec-http` | Transitive | `< 4.1.136.Final` | `4.1.136.Final` | [GHSA-4mp9-239f-g9hg](https://github.com/advisories/GHSA-4mp9-239f-g9hg) / CVE-2026-59898 | Netty: WebSockets V07/V08 handshaker missing Connection/Upgrade validation |
| [#43](https://github.com/chmikiro/tunneld/security/dependabot/43) | `io.netty:netty-codec-http` | Transitive | `< 4.1.136.Final` | `4.1.136.Final` | [GHSA-q4f6-jm68-57ww](https://github.com/advisories/GHSA-q4f6-jm68-57ww) / CVE-2026-59899 | Netty: [HttpContentEncoder] Unbounded Per-Connection Queue Growth via HTTP/1.1 Pipelining Leads to Denial of Service |
| [#44](https://github.com/chmikiro/tunneld/security/dependabot/44) | `io.netty:netty-codec-http2` | Transitive | `< 4.1.136.Final` | `4.1.136.Final` | [GHSA-c69g-56f8-xwqj](https://github.com/advisories/GHSA-c69g-56f8-xwqj) / CVE-2026-59900 | Netty: [codec-http2] Lack of Host Header Deduplication in HTTP/2→HTTP/1.x Translation Leads to Request Routing Bypass |
| [#46](https://github.com/chmikiro/tunneld/security/dependabot/46) | `io.netty:netty-codec-http` | Transitive | `< 4.1.136.Final` | `4.1.136.Final` | [GHSA-gcjf-9mgh-3p7g](https://github.com/advisories/GHSA-gcjf-9mgh-3p7g) / CVE-2026-59921 | Netty: CRLF Injection via Multipart Filename in Netty HttpPostRequestEncoder |
| [#48](https://github.com/chmikiro/tunneld/security/dependabot/48) | `org.jetbrains.kotlin:kotlin-gradle-plugin` | Direct | `< 2.4.20-Beta1` | `2.4.20-Beta1` | [GHSA-r937-wjx7-w2jp](https://github.com/advisories/GHSA-r937-wjx7-w2jp) / CVE-2026-53914 | JetBrains Kotlin: Unsafe Deserialization in Kotlin Build Cache Enables Code Execution |
| [#49](https://github.com/chmikiro/tunneld/security/dependabot/49) | `io.netty:netty-codec-http` | Transitive | `<= 4.1.136.Final` | `4.1.137.Final` | [GHSA-8c42-7qj2-3j46](https://github.com/advisories/GHSA-8c42-7qj2-3j46) / CVE-2026-59903 | Netty Vulnerable to Cache Poisoning and Information Disclosure via CORS Vary Header Overwrite |
| [#50](https://github.com/chmikiro/tunneld/security/dependabot/50) | `io.netty:netty-handler` | Transitive | `<= 4.1.136.Final` | `4.1.137.Final` | [GHSA-fccg-mwvh-qqg4](https://github.com/advisories/GHSA-fccg-mwvh-qqg4) / CVE-2026-75596 | Netty: Fragmented ClientHello records trigger quadratic pre-handshake reassembly in default SNI parsing |
| [#56](https://github.com/chmikiro/tunneld/security/dependabot/56) | `org.bouncycastle:bcprov-jdk18on` | Transitive | `>= 1.74, < 1.80.2` | `1.80.2` | [GHSA-c3fc-8qff-9hwx](https://github.com/advisories/GHSA-c3fc-8qff-9hwx) / CVE-2026-0636 | Bouncy Castle has an LDAP injection |

### Low (2)

| Alert | Package | Relationship | Vulnerable range | Patched | Advisory / CVE | Summary |
|---:|---|---|---|---|---|---|
| [#13](https://github.com/chmikiro/tunneld/security/dependabot/13) | `io.netty:netty-codec-http` | Transitive | `< 4.1.125.Final` | `4.1.125.Final` | [GHSA-fghv-69vj-qj49](https://github.com/advisories/GHSA-fghv-69vj-qj49) / CVE-2025-58056 | Netty vulnerable to request smuggling due to incorrect parsing of chunk extensions |
| [#22](https://github.com/chmikiro/tunneld/security/dependabot/22) | `io.netty:netty-handler-proxy` | Transitive | `<= 4.1.132.Final` | `4.1.133.Final` | [GHSA-45q3-82m4-75jr](https://github.com/advisories/GHSA-45q3-82m4-75jr) / CVE-2026-42578 | Netty has HTTP Header Injection via HttpProxyHandler Disabled Validation (Incomplete Fix CVE-2025-67735) |

## Interpretation and limitations

- Snapshot source: GitHub REST API `GET /repos/chmikiro/tunneld/dependabot/alerts`, retrieved with the updated PAT.
- All 56 returned records had state `open`; no dismissed, auto-dismissed, or fixed records were returned at retrieval time.
- The report is an inventory of GitHub advisories, not a penetration test or proof of exploitability.
- No dependency graph resolution, build, test, code changes, or GitHub writes were performed.
- Dependency upgrades should be implemented separately, with compatibility checks, builds, and tests.
