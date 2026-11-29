package dev.caraalink.wireless

import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test
import java.net.InetAddress

class LanLinkTest {
    @Test
    fun subnetUsesGatewayPrefixAndSkipsLocalAndGateway() {
        val phone = InetAddress.getByName("192.168.1.23") as java.net.Inet4Address
        val gateway = InetAddress.getByName("192.168.1.1") as java.net.Inet4Address
        val hosts = LanLink.subnetHosts(phone, gateway)

        assertEquals(252, hosts.size)
        assertTrue(hosts.contains("192.168.1.2"))
        assertTrue(hosts.contains("192.168.1.24"))
        assertFalse(hosts.contains("192.168.1.1"))
        assertFalse(hosts.contains("192.168.1.23"))
        assertFalse(hosts.contains("192.168.1.0"))
        assertFalse(hosts.contains("192.168.1.255"))
    }

    @Test
    fun fallsBackToPhonesOwnPrefixWhenGatewayIsUnknown() {
        val phone = InetAddress.getByName("10.0.0.5") as java.net.Inet4Address
        val hosts = LanLink.subnetHosts(phone, null)

        assertEquals(253, hosts.size)
        assertTrue(hosts.contains("10.0.0.1"))
        assertFalse(hosts.contains("10.0.0.5"))
    }
}
