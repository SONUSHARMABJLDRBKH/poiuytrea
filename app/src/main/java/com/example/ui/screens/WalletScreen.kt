package com.example.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.AccountBalance
import androidx.compose.material.icons.rounded.CardGiftcard
import androidx.compose.material.icons.rounded.CheckCircle
import androidx.compose.material.icons.rounded.Info
import androidx.compose.material.icons.rounded.MonetizationOn
import androidx.compose.material.icons.rounded.QrCode2
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.unit.dp
import com.example.data.local.AppLanguage
import com.example.data.local.UserEntity
import com.example.data.local.WithdrawalRequestEntity
import com.example.data.repository.RewardTier
import com.example.data.repository.WithdrawalMethod
import com.example.ui.components.formatIndianNumber
import com.example.ui.components.tr
import com.example.ui.theme.CorrectGreen
import com.example.ui.theme.ElectricCyan
import com.example.ui.theme.GoldCoin
import com.example.ui.theme.GoldContainer
import com.example.ui.theme.GoldWarm
import com.example.ui.theme.NeonCoral
import com.example.ui.theme.SurfaceBorder
import com.example.ui.theme.SurfaceCard
import com.example.ui.theme.SurfaceElevated
import com.example.ui.theme.TextMuted
import com.example.ui.theme.TextPrimary
import com.example.ui.theme.TextSecondary
import com.example.ui.theme.VioletGlow
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

@Composable
fun WalletScreen(
    user: UserEntity,
    withdrawals: List<WithdrawalRequestEntity>,
    language: AppLanguage,
    onSubmitWithdrawal: (WithdrawalMethod, RewardTier, String) -> Unit,
    modifier: Modifier = Modifier
) {
    var selectedTier by remember { mutableStateOf(RewardTier.TIER_5K) }
    var selectedMethod by remember { mutableStateOf(WithdrawalMethod.UPI) }
    var upiId by remember { mutableStateOf("") }
    var bankHolder by remember { mutableStateOf("") }
    var bankAccount by remember { mutableStateOf("") }
    var bankIfsc by remember { mutableStateOf("") }
    var giftBrandAndContact by remember { mutableStateOf("") }

    val estimatedInr = when {
        user.coins >= 100_000L -> (user.coins / 1_000L).toInt()
        else -> ((user.coins / 5_000L) * 10L).toInt()
    }

    val fieldColors = OutlinedTextFieldDefaults.colors(
        focusedBorderColor = ElectricCyan,
        unfocusedBorderColor = SurfaceBorder,
        focusedLabelColor = ElectricCyan,
        unfocusedLabelColor = TextSecondary,
        focusedTextColor = TextPrimary,
        unfocusedTextColor = TextPrimary,
        cursorColor = ElectricCyan
    )

    Box(modifier = modifier.fillMaxSize()) {
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .widthIn(max = 600.dp)
                .align(Alignment.TopCenter),
            contentPadding = PaddingValues(horizontal = 16.dp, vertical = 12.dp),
            verticalArrangement = Arrangement.spacedBy(14.dp)
        ) {
            // Balance Card
            item {
                Surface(
                    shape = RoundedCornerShape(24.dp),
                    color = GoldContainer,
                    border = androidx.compose.foundation.BorderStroke(1.dp, GoldCoin.copy(alpha = 0.65f)),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Column(
                        modifier = Modifier
                            .background(
                                Brush.horizontalGradient(
                                    listOf(GoldContainer, VioletGlow.copy(alpha = 0.28f))
                                )
                            )
                            .padding(18.dp)
                    ) {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Column {
                                Text(
                                    text = tr(language, "Your Coin Wallet", "आपका कॉइन वॉलेट", "Aapka Coin Wallet"),
                                    style = MaterialTheme.typography.titleSmall,
                                    color = GoldWarm
                                )
                                Text(
                                    text = "${formatIndianNumber(user.coins)} Coins",
                                    style = MaterialTheme.typography.displayMedium,
                                    color = GoldCoin,
                                    fontWeight = FontWeight.Bold
                                )
                            }
                            Icon(
                                imageVector = Icons.Rounded.MonetizationOn,
                                contentDescription = "Coins",
                                tint = GoldCoin,
                                modifier = Modifier.size(44.dp)
                            )
                        }
                        Spacer(Modifier.height(8.dp))
                        Text(
                            text = "5,000 Coins = ₹10 INR  •  1,00,000 Coins = ₹100 INR",
                            style = MaterialTheme.typography.labelLarge,
                            color = TextPrimary
                        )
                        Text(
                            text = tr(
                                language,
                                "Redeemable Value: ₹$estimatedInr INR",
                                "वर्तमान वैल्यू: ₹$estimatedInr INR",
                                "Abhi ki Value: ₹$estimatedInr INR"
                            ),
                            style = MaterialTheme.typography.bodySmall,
                            color = ElectricCyan
                        )
                    }
                }
            }

            // Tier Selection
            item {
                Text(
                    text = tr(language, "1. Select Reward Pack", "1. रिडीम पैक चुनें", "1. Reward Pack Chuno"),
                    style = MaterialTheme.typography.titleMedium,
                    color = TextPrimary,
                    fontWeight = FontWeight.Bold
                )
                Spacer(Modifier.height(8.dp))
                Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    RewardTier.entries.forEach { tier ->
                        val isSelected = selectedTier == tier
                        val canAfford = user.coins >= tier.coinsRequired
                        Surface(
                            modifier = Modifier
                                .fillMaxWidth()
                                .clip(RoundedCornerShape(16.dp))
                                .clickable { selectedTier = tier }
                                .testTag("tier_${tier.name}"),
                            color = if (isSelected) ElectricCyan.copy(alpha = 0.16f) else SurfaceCard,
                            shape = RoundedCornerShape(16.dp),
                            border = androidx.compose.foundation.BorderStroke(
                                1.5.dp,
                                if (isSelected) ElectricCyan else SurfaceBorder
                            )
                        ) {
                            Row(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .padding(horizontal = 14.dp, vertical = 14.dp),
                                horizontalArrangement = Arrangement.SpaceBetween,
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Text(
                                    text = if (language == AppLanguage.HINDI) tier.labelHi else tier.labelEn,
                                    style = MaterialTheme.typography.titleSmall,
                                    color = TextPrimary,
                                    fontWeight = FontWeight.Bold
                                )
                                Text(
                                    text = if (canAfford) {
                                        tr(language, "Available", "उपलब्ध", "Ready")
                                    } else {
                                        tr(
                                            language,
                                            "Need ${formatIndianNumber(tier.coinsRequired - user.coins)} more",
                                            "${formatIndianNumber(tier.coinsRequired - user.coins)} कम",
                                            "${formatIndianNumber(tier.coinsRequired - user.coins)} aur chahiye"
                                        )
                                    },
                                    style = MaterialTheme.typography.labelMedium,
                                    color = if (canAfford) CorrectGreen else TextMuted
                                )
                            }
                        }
                    }
                }
            }

            // Withdrawal Method Selection: UPI / Bank / Gift Card
            item {
                Text(
                    text = tr(language, "2. Withdrawal Method", "2. निकासी का तरीका", "2. Withdrawal Option Chuno"),
                    style = MaterialTheme.typography.titleMedium,
                    color = TextPrimary,
                    fontWeight = FontWeight.Bold
                )
                Spacer(Modifier.height(8.dp))
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    WithdrawalMethod.entries.forEach { method ->
                        val selected = selectedMethod == method
                        val icon = when (method) {
                            WithdrawalMethod.UPI -> Icons.Rounded.QrCode2
                            WithdrawalMethod.BANK -> Icons.Rounded.AccountBalance
                            WithdrawalMethod.GIFT -> Icons.Rounded.CardGiftcard
                        }
                        Surface(
                            modifier = Modifier
                                .weight(1f)
                                .clip(RoundedCornerShape(16.dp))
                                .clickable { selectedMethod = method }
                                .testTag("method_${method.code}"),
                            color = if (selected) NeonCoral.copy(alpha = 0.22f) else SurfaceCard,
                            shape = RoundedCornerShape(16.dp),
                            border = androidx.compose.foundation.BorderStroke(
                                1.5.dp,
                                if (selected) NeonCoral else SurfaceBorder
                            )
                        ) {
                            Column(
                                modifier = Modifier.padding(vertical = 12.dp, horizontal = 6.dp),
                                horizontalAlignment = Alignment.CenterHorizontally
                            ) {
                                Icon(
                                    icon,
                                    contentDescription = method.labelEn,
                                    tint = if (selected) NeonCoral else TextSecondary,
                                    modifier = Modifier.size(22.dp)
                                )
                                Spacer(Modifier.height(4.dp))
                                Text(
                                    text = if (language == AppLanguage.HINDI) method.labelHi else method.labelEn,
                                    style = MaterialTheme.typography.labelMedium,
                                    color = TextPrimary,
                                    fontWeight = FontWeight.Bold
                                )
                            }
                        }
                    }
                }
            }

            // Input Details Form
            item {
                Surface(
                    color = SurfaceCard,
                    shape = RoundedCornerShape(20.dp),
                    border = androidx.compose.foundation.BorderStroke(1.dp, SurfaceBorder),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Column(
                        modifier = Modifier.padding(16.dp),
                        verticalArrangement = Arrangement.spacedBy(10.dp)
                    ) {
                        when (selectedMethod) {
                            WithdrawalMethod.UPI -> {
                                OutlinedTextField(
                                    value = upiId,
                                    onValueChange = { upiId = it },
                                    label = { Text(tr(language, "Enter UPI ID (e.g. name@okaxis)", "UPI आईडी दर्ज करें", "UPI ID daalein (e.g. name@ybl)")) },
                                    singleLine = true,
                                    colors = fieldColors,
                                    shape = RoundedCornerShape(14.dp),
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .testTag("upi_input")
                                )
                            }
                            WithdrawalMethod.BANK -> {
                                OutlinedTextField(
                                    value = bankHolder,
                                    onValueChange = { bankHolder = it },
                                    label = { Text(tr(language, "Account Holder Name", "खाताधारक का नाम", "Account Holder Name")) },
                                    singleLine = true,
                                    keyboardOptions = KeyboardOptions(imeAction = ImeAction.Next),
                                    colors = fieldColors,
                                    shape = RoundedCornerShape(14.dp),
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .testTag("bank_holder_input")
                                )
                                OutlinedTextField(
                                    value = bankAccount,
                                    onValueChange = { bankAccount = it },
                                    label = { Text(tr(language, "Account Number", "खाता संख्या", "Bank Account Number")) },
                                    singleLine = true,
                                    keyboardOptions = KeyboardOptions(imeAction = ImeAction.Next),
                                    colors = fieldColors,
                                    shape = RoundedCornerShape(14.dp),
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .testTag("bank_account_input")
                                )
                                OutlinedTextField(
                                    value = bankIfsc,
                                    onValueChange = { bankIfsc = it.uppercase() },
                                    label = { Text(tr(language, "IFSC Code", "IFSC कोड", "IFSC Code")) },
                                    singleLine = true,
                                    colors = fieldColors,
                                    shape = RoundedCornerShape(14.dp),
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .testTag("bank_ifsc_input")
                                )
                            }
                            WithdrawalMethod.GIFT -> {
                                OutlinedTextField(
                                    value = giftBrandAndContact,
                                    onValueChange = { giftBrandAndContact = it },
                                    label = {
                                        Text(
                                            tr(
                                                language,
                                                "Brand & Email (e.g. Amazon - you@mail.com)",
                                                "ब्रांड और ईमेल (जैसे Amazon - email)",
                                                "Gift Card Brand aur Email/Phone"
                                            )
                                        )
                                    },
                                    singleLine = true,
                                    colors = fieldColors,
                                    shape = RoundedCornerShape(14.dp),
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .testTag("gift_input")
                                )
                            }
                        }

                        val canAfford = user.coins >= selectedTier.coinsRequired
                        val destinationSummary = when (selectedMethod) {
                            WithdrawalMethod.UPI -> upiId.trim()
                            WithdrawalMethod.BANK -> {
                                val last4 = bankAccount.trim().takeLast(4)
                                if (bankHolder.isNotBlank() && bankAccount.trim().length >= 6 && bankIfsc.trim().length >= 6) {
                                    "${bankHolder.trim()} • A/C ****$last4 (${bankIfsc.trim()})"
                                } else ""
                            }
                            WithdrawalMethod.GIFT -> giftBrandAndContact.trim()
                        }

                        Button(
                            onClick = {
                                onSubmitWithdrawal(selectedMethod, selectedTier, destinationSummary)
                                upiId = ""
                                bankHolder = ""
                                bankAccount = ""
                                bankIfsc = ""
                                giftBrandAndContact = ""
                            },
                            enabled = canAfford && destinationSummary.length >= 4,
                            shape = RoundedCornerShape(16.dp),
                            colors = ButtonDefaults.buttonColors(containerColor = CorrectGreen),
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(52.dp)
                                .testTag("submit_withdrawal_button")
                        ) {
                            Text(
                                text = tr(
                                    language,
                                    "REQUEST ₹${selectedTier.amountInr} WITHDRAWAL",
                                    "₹${selectedTier.amountInr} रिडीम रिक्वेस्ट भेजें",
                                    "REDEEM ₹${selectedTier.amountInr} (${formatIndianNumber(selectedTier.coinsRequired)}c)"
                                ),
                                color = Color.White,
                                fontWeight = FontWeight.Bold
                            )
                        }

                        Row(verticalAlignment = Alignment.Top) {
                            Icon(
                                Icons.Rounded.Info,
                                contentDescription = null,
                                tint = TextMuted,
                                modifier = Modifier.size(16.dp)
                            )
                            Spacer(Modifier.width(6.dp))
                            Text(
                                text = tr(
                                    language,
                                    "Offline Wallet Ledger: Withdrawal requests are recorded safely on your device with 'Pending Review' status.",
                                    "ऑफलाइन वॉलेट: आपकी रिडीम रिक्वेस्ट डिवाइस में 'Pending Review' स्टेटस के साथ सेव होती है।",
                                    "Offline Wallet: Aapki withdrawal request phone mein 'Pending Review' ke saath safe save hoti hai."
                                ),
                                style = MaterialTheme.typography.labelSmall,
                                color = TextMuted
                            )
                        }
                    }
                }
            }

            // History Section
            item {
                Text(
                    text = tr(language, "Withdrawal History", "निकासी इतिहास", "Withdrawal History"),
                    style = MaterialTheme.typography.titleMedium,
                    color = TextPrimary,
                    fontWeight = FontWeight.Bold
                )
            }

            if (withdrawals.isEmpty()) {
                item {
                    Surface(
                        color = SurfaceCard,
                        shape = RoundedCornerShape(18.dp),
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Text(
                            text = tr(
                                language,
                                "No withdrawals yet. Earn 5,000 coins by playing quizzes & puzzles!",
                                "अभी तक कोई निकासी नहीं हुई। क्विज़ और पहेलियाँ खेलकर 5,000 कॉइन कमाएं!",
                                "Abhi tak koi withdrawal nahi hua. Quiz & puzzle khel kar 5,000 coins kamao!"
                            ),
                            style = MaterialTheme.typography.bodyMedium,
                            color = TextSecondary,
                            modifier = Modifier.padding(16.dp)
                        )
                    }
                }
            } else {
                items(withdrawals, key = { it.id }) { req ->
                    val dateStr = remember(req.createdAt) {
                        SimpleDateFormat("dd MMM, hh:mm a", Locale.getDefault()).format(Date(req.createdAt))
                    }
                    Surface(
                        color = SurfaceCard,
                        shape = RoundedCornerShape(18.dp),
                        border = androidx.compose.foundation.BorderStroke(1.dp, SurfaceBorder),
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(14.dp),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Column(modifier = Modifier.weight(1f)) {
                                Text(
                                    text = "${req.method} • ₹${req.amountInr} INR",
                                    style = MaterialTheme.typography.titleSmall,
                                    color = GoldCoin,
                                    fontWeight = FontWeight.Bold
                                )
                                Text(
                                    text = req.destinationSummary,
                                    style = MaterialTheme.typography.bodySmall,
                                    color = TextPrimary
                                )
                                Text(
                                    text = "$dateStr • -${formatIndianNumber(req.coinsSpent)} coins",
                                    style = MaterialTheme.typography.labelSmall,
                                    color = TextMuted
                                )
                            }
                            Surface(
                                color = ElectricCyan.copy(alpha = 0.16f),
                                shape = RoundedCornerShape(50)
                            ) {
                                Row(
                                    modifier = Modifier.padding(horizontal = 10.dp, vertical = 5.dp),
                                    verticalAlignment = Alignment.CenterVertically
                                ) {
                                    Icon(
                                        Icons.Rounded.CheckCircle,
                                        contentDescription = null,
                                        tint = ElectricCyan,
                                        modifier = Modifier.size(14.dp)
                                    )
                                    Spacer(Modifier.width(4.dp))
                                    Text(
                                        text = req.status,
                                        style = MaterialTheme.typography.labelSmall,
                                        color = ElectricCyan
                                    )
                                }
                            }
                        }
                    }
                }
            }
        }
    }
}
