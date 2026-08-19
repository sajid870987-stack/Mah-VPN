package com.example.domain.model

data class FaqItem(
    val id: String,
    val question: String,
    val answer: String,
    val category: String = "General"
) {
    companion object {
        val DEFAULT_FAQS = listOf(
            FaqItem(
                id = "faq_1",
                question = "What is MahVPN?",
                answer = "MahVPN is a high-speed, secure, and privacy-first Virtual Private Network (VPN) designed to protect your online identity, encrypt your web traffic, and bypass regional geo-restrictions with zero bandwidth throttling."
            ),
            FaqItem(
                id = "faq_2",
                question = "How does MahVPN work?",
                answer = "When you connect to MahVPN, your device creates an encrypted tunnel to one of our secure high-speed remote servers. All your internet data passes through this tunnel, masking your real IP address and preventing ISPs or hackers from intercepting your data."
            ),
            FaqItem(
                id = "faq_3",
                question = "How do I connect to a server?",
                answer = "Simply tap the large circular Connect button on the Home screen for Auto Select, or browse the Servers tab to choose a specific country and city location."
            ),
            FaqItem(
                id = "faq_4",
                question = "Which VPN protocol is best?",
                answer = "WireGuard is recommended for the fastest connection speeds and lowest battery consumption. OpenVPN (UDP/TCP) is ideal for heavy firewalls, and IKEv2 is great for mobile roaming stability."
            ),
            FaqItem(
                id = "faq_5",
                question = "What is the Kill Switch feature?",
                answer = "The Kill Switch automatically blocks all internet traffic if your VPN connection unexpectedly drops, ensuring unencrypted sensitive data is never leaked to the public internet."
            ),
            FaqItem(
                id = "faq_6",
                question = "Do you log any browsing activity?",
                answer = "No. MahVPN operates under a strict, independently verified No-Logs Policy. We never track, store, or share your browsing history, DNS requests, traffic destination, or IP addresses."
            ),
            FaqItem(
                id = "faq_7",
                question = "How do I upgrade to Premium?",
                answer = "Navigate to the Premium tab, select either a Monthly or Yearly subscription plan, and proceed with secure checkout to unlock all 60+ countries and priority high-speed servers."
            )
        )
    }
}
