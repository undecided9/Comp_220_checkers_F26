public class Piece {
    private boolean team;
    private boolean title;

    
    
    //Team(false = team b, true = team w), Title( false = man, true = King)
    public Piece(boolean team, boolean title) {
        this.team = team;
        this.title = title;
    }
    
    public boolean getTeam(){
        return team;
    }
    
    public boolean getTitle(){
        return title;
    }
    
    public void setTitle(boolean newTitle){
        this.title = newTitle;
    }

}