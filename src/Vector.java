public class Vector
{
    private Object data[];
    private int count;

    public Vector(int capacity)
    {
        data = new Object[capacity];
        count = 0;
    }

    public int size()
    {
        return count;
    }

    public boolean isEmpty()
    {
        return size() == 0;
    }

    public Object get(int index)
    {
        return data[index];
    }

    public void set(int index, Object obj)
    {
        data[index] = obj;
    }

    public boolean contains(Object obj)
    {
        for(int i=0;i<count;i++)
        {
            if(data[i] == obj) return true;
        }
        return false;
    }

    public void addFirst(Object item)
    {
        count++;
        for (int i = count; i > 0; i--){
            data[i] = data[i - 1];
        }
        data[0] = item;
    }

    public void addLast(Object o) {
        if (data[count] == null){
            data[count] = o;
            count++;
        }
        else {
            extendCapacity();
            addLast(o);
        }
    }

	/*
	public boolean binarySearch(Object key)
	{
	int start = 0;
	int end = count - 1;
	while(start <= end)
	{
		int middle = (start + end + 1) / 2;
		if(key < data[middle]) end = middle -1;
		else if(key > data[middle]) start = middle + 1;
		else return true;
	}
	return false;
	}
	*/

    public Object getFirst()
    {
        return data[0];
    }

    public Object getLast()
    {
        return data[count - 1];
    }

    public void removeLast()
    {
        count--;
    }

    public void removeFirst() {
        for (int i = 1; i < count; i++){
            data[i-1] = data[i];
        }
        count --;
    }

    public void reverse(){
        int swap = count / 2;
        for (int i = 0; i < swap; i++){
            Object temp = data[i];
            data[i] = data[count - i -1];
            data[count - i - 1] = temp;
        }
    }

    public Vector repeat(){
        Vector v = new Vector(100);

        for (int i = count-1; i > -1; i--){
            v.addFirst(data[i]);
            v.addFirst(data[i]);

        }

        return v;
    }

    public Vector interleave(Vector v2){
        v2 = v2.repeat();
        for (int i= 0; i< v2.size(); i = i + 2){
            v2.set(i, data[i/2]);
        }
        return v2;
    }

    private void extendCapacity(){
        Object[] data2 = new Object[ 2 * data.length];
        for (int i =  0; i< count; i++){
            data2[i] = data[i];
        }
        data = data2;
    }

    public String toString(){
        String printVector = "(";
        for (int i = 0; i < count; i++){
            if (i > 0) {
                printVector += ",";
            }
            printVector += data[i];
        }
        printVector = printVector + ")";
        return printVector;
    }
}

