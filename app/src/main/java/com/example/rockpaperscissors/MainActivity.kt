package com.example.rockpaperscissors

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.rockpaperscissors.ui.theme.RockPaperScissorsTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            RockPaperScissorsTheme {
                Rps()
            }
        }
    }
}

val PrimaryBlue = Color(0xFF2D2599)
@Composable
fun Rps(){
    var handImage by remember { mutableStateOf(R.drawable.male_hand) }
    var computerHandImage by remember { mutableStateOf(R.drawable.female_hand) }
    var gameResult by remember { mutableStateOf("Give a Move ") }
    var computerMove by remember { mutableStateOf(-1) }

    fun playGame(playerMove: Int) {
        computerMove = (0..2).random()

        computerHandImage = when(computerMove) {
            0 -> R.drawable.r_stone
            1 -> R.drawable.r_paper
            2 -> R.drawable.r_scis
            else -> R.drawable.female_hand
        }

        gameResult = when {
            playerMove == computerMove -> "It's a tie!"
            (playerMove == 0 && computerMove == 2) ||
                    (playerMove == 1 && computerMove == 0) ||
                    (playerMove == 2 && computerMove == 1) -> "You win!"
            else -> "Computer wins!"
        }
    }

    Column(
        modifier= Modifier
            .fillMaxSize()
            .background(color=PrimaryBlue)
            .padding(12.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ){
        Box(
            modifier = Modifier
                .size(width=200.dp,height=50.dp)
                .background(color =Color.Black,
                    shape=RoundedCornerShape(15.dp)),
            contentAlignment = Alignment.Center
        ){
            Text(
                text="Computer Move",
                color=Color.White,
                fontWeight = FontWeight.Bold,
                fontSize = 20.sp
            )}
        Spacer(modifier = Modifier.height(20.dp))
        Image(
            modifier= Modifier
                .size(220.dp),
            painter = painterResource(computerHandImage),
            contentDescription = null)
        Spacer(modifier = Modifier.height(30.dp))
        Text(
            text = gameResult,
            fontWeight = FontWeight.Bold,
            color = Color.Black,
            fontSize = 20.sp,
            modifier = Modifier
                .background(
                    color = Color.White,
                    shape = RoundedCornerShape(8.dp)
                )
                .padding(horizontal = 16.dp, vertical = 8.dp) // A
        )
        Spacer(modifier = Modifier.height(30.dp))
        Image(
            modifier= Modifier
                .size(220.dp),
            painter = painterResource(handImage),
            contentDescription = null)
        Spacer(modifier = Modifier.height(20.dp))
        Row(){
            Column(
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Box(
                    modifier = Modifier
                        .size(80.dp)
                        .background(Color.Gray, CircleShape) // circular background
                        .clickable {
                            handImage=R.drawable.hand_1
                            playGame(0)

                        },
                    contentAlignment = Alignment.Center
                ) {
                    Image(
                        painter = painterResource(R.drawable.stone),
                        contentDescription = null,
                        modifier = Modifier.size(80.dp)
                    )
                }

                Spacer(modifier = Modifier.height(8.dp))

                Text(
                    text = "Rock",
                    color = Color.White,
                    fontWeight = FontWeight.Bold,
                    fontSize = 18.sp
                )
            }
            Spacer(modifier = Modifier.width(20.dp))
            Column(
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Box(
                    modifier = Modifier
                        .size(80.dp)
                        .background(Color.Gray, CircleShape) // circular background
                        .clickable {
                            handImage=R.drawable.paper_hand
                            playGame(1)
                        },
                    contentAlignment = Alignment.Center
                ) {
                    Image(
                        painter = painterResource(R.drawable.mask_group),
                        contentDescription = null,
                        modifier = Modifier.size(80.dp)
                    )
                }

                Spacer(modifier = Modifier.height(8.dp))

                Text(
                    text = "Paper",
                    color = Color.White,
                    fontWeight = FontWeight.Bold,
                    fontSize = 18.sp
                )
            }
            Spacer(modifier = Modifier.width(20.dp))
            Column(
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Box(
                    modifier = Modifier
                        .size(80.dp)
                        .background(Color.Gray, CircleShape)
                        .clickable {
                            handImage=R.drawable.hand_2
                            playGame(2)
                        },
                    contentAlignment = Alignment.Center
                ) {
                    Image(
                        painter = painterResource(R.drawable.scissors),
                        contentDescription = null,
                        modifier = Modifier.size(80.dp)
                    )
                }

                Spacer(modifier = Modifier.height(8.dp))

                Text(
                    text = "Scissors",
                    color = Color.White,
                    fontWeight = FontWeight.Bold,
                    fontSize = 18.sp
                )
            }




        }
        Spacer(modifier = Modifier.height(20.dp))
        Box(
            modifier = Modifier
                .size(width=200.dp,height=50.dp)
                .background(color =Color.Black,
                    shape=RoundedCornerShape(15.dp)),
            contentAlignment = Alignment.Center
        ){
            Text(
                text="Your Move",
                color=Color.White,
                fontWeight = FontWeight.Bold,
                fontSize = 20.sp
            )}



    }}


@Preview
@Composable
fun ShowPreview() {
    RockPaperScissorsTheme {
        Rps()
    }
}