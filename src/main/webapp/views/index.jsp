<%@page language="java" %>
<!DOCTYPE html>
<html lang="en" xml:lang="en">
    <head>
        <title>Alien</title>
        <link rel="stylesheet" href="style.css">
    </head>
    <body>
        <div class="center">
            <h2 style="text-align: center;">
                Alien form
            </h2>

            <form action="addAlien">
                <label for="id">Alien Id:</label>
                <input type="number" id="id" name="id" placeholder="Enter id..">

                <label for="name">Alien Name:</label>
                <input type="text" id="name" name="name" placeholder="Enter name..">

                <label for="mark">Alien Mark:</label>
                <input type="text" id="mark" name="mark" placeholder="Enter mark..">

                <input type="submit" value="Submit">
            </form>

        </div>

    </body>
</html>