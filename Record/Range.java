package Record;

public record Range(int start, int end) {
//compact constructor
        public Range {
                if (end <= start) {
                        throw new IllegalArgumentException("End cannot be lesser than start");
                }
                //gives error
//                this.start=start;
//                this.end=end;
        }

     //canonical constructor
//        public Range(int start,int end){
//                this.start=start;
//                this.end=end;
//        }

}
