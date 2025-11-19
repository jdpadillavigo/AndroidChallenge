package com.example.androidchallenge.card.presentation

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.androidchallenge.R
import com.example.androidchallenge.card.domain.Card
import com.example.androidchallenge.ui.theme.CardColor1
import com.example.androidchallenge.ui.theme.CardColor2

@Composable
fun CardScreen(
    modifier: Modifier = Modifier,
    card: Card
) {
    LazyColumn(
        modifier = modifier
            .fillMaxSize()
            .background(Color.White),
        verticalArrangement = Arrangement.Center
    ) {
        item {
            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .fillMaxHeight(0.9f)
                    .padding(20.dp),
                shape = RoundedCornerShape(25.dp),
            ) {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .fillMaxHeight(0.5f)
                        .background(CardColor1)
                        .padding(20.dp),
                    verticalArrangement = Arrangement.spacedBy(15.dp)
                ) {
                    Text(
                        text = card.type,
                        color = CardColor2,
                        fontSize = 32.sp,
                        fontWeight = FontWeight.ExtraBold
                    )
                    Row {
                        Text(
                            text = card.flight + "  ///  " + card.date,
                            color = CardColor2,
                            fontWeight = FontWeight.Bold
                        )
                        Spacer(modifier = Modifier.weight(1f))
                        Image(
                            painter = painterResource(R.drawable.circle),
                            contentDescription = "",
                        )
                    }
                    LabelText(modifier = Modifier, card.passenger, "PASSENGER")
                    Row {
                        LabelText(
                            modifier = Modifier.fillMaxWidth(0.5f),
                            card.boardingTime, "BOARDING TIME"
                        )
                        Spacer(modifier = Modifier.width(20.dp))
                        LabelText(modifier = Modifier, card.gate, "GATE")
                    }
                    Row(
                        horizontalArrangement = Arrangement.spacedBy(20.dp)
                    ) {
                        LabelText(
                            modifier = Modifier.fillMaxWidth(0.5f),
                            card.classPassenger, "CLASS"
                        )
                        LabelText(
                            modifier = Modifier.fillMaxWidth(0.4f),
                            card.zone, "ZONE"
                        )
                        LabelText(modifier = Modifier, card.seat, "SEAT")
                    }
                }
                Column(
                    modifier = Modifier
                        .fillMaxSize()
                        .background(CardColor2)
                        .padding(20.dp),
                    verticalArrangement = Arrangement.spacedBy(20.dp)
                ) {
                    Row(
                        modifier = Modifier.fillMaxHeight(0.8f),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Column(
                            modifier = Modifier.fillMaxWidth(0.5f),
                            horizontalAlignment = Alignment.CenterHorizontally
                        ) {
                            Box(
                                contentAlignment = Alignment.Center,
                                modifier = Modifier.fillMaxSize()
                            ) {
                                Image(
                                    painter = painterResource(R.drawable.square),
                                    contentDescription = "",
                                    modifier = Modifier.align(Alignment.TopStart)
                                )
                                Image(
                                    painter = painterResource(R.drawable.square2),
                                    contentDescription = "",
                                    modifier = Modifier.align(Alignment.TopEnd)
                                )
                                Column(
                                    modifier = Modifier.align(Alignment.CenterStart)
                                ) {
                                    Image(
                                        painter = painterResource(R.drawable.square3),
                                        contentDescription = "",
                                    )
                                    Image(
                                        painter = painterResource(R.drawable.square4),
                                        contentDescription = "",
                                    )
                                }
                                Column(
                                    horizontalAlignment = Alignment.CenterHorizontally,
                                    verticalArrangement = Arrangement.SpaceBetween
                                ) {
                                    Airport(card.ori, card.origin)
                                    Image(
                                        painter = painterResource(R.drawable.arrowdown),
                                        contentDescription = ""
                                    )
                                    Airport(card.dest, card.destiny)
                                }
                            }
                        }
                        Image(
                            painter = painterResource(id = card.QR),
                            contentDescription = "",
                            modifier = Modifier.fillMaxSize()
                        )
                    }
                    Row{
                        Button(
                            onClick = {},
                            colors = ButtonDefaults.buttonColors(
                                containerColor = CardColor2,
                                contentColor = CardColor1
                            ),
                            border = BorderStroke(1.dp, CardColor1),
                            shape = CircleShape,
                            modifier = Modifier.size(40.dp),
                            contentPadding = PaddingValues(0.dp)
                        ) {
                            Text(
                                text = "?",
                                fontSize = 20.sp
                            )
                        }
                        Spacer(modifier = Modifier.weight(1f))
                        Button(
                            onClick = {},
                            colors = ButtonDefaults.buttonColors(
                                containerColor = CardColor1,
                                contentColor = CardColor2
                            ),
                        ) {
                            Text(
                                text = "Add to Wallet"
                            )
                        }
                    }
                }
            }
        }
    }
}

@Composable
fun LabelText(modifier: Modifier, text1: String, text2: String) {
    Column(modifier = modifier) {
        Text(
            text = text1,
            color = CardColor2,
            fontWeight = FontWeight.Bold
        )
        HorizontalDivider(
            color = CardColor2.copy(alpha = 0.30f)
        )
        Text(
            text = text2,
            color = CardColor2.copy(alpha = 0.30f),
        )
    }
}

@Composable
fun Airport(
    abbreviation: String,
    cityName: String
) {
    Column(
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(
            text = abbreviation,
            color = CardColor1,
            fontSize = 26.sp,
            fontWeight = FontWeight.Bold
        )
        Text(
            text = cityName,
            color = CardColor1
        )
    }
}