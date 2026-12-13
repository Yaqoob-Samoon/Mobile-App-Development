package com.example.assignment;

import android.os.Parcel;
import android.os.Parcelable;

public class Subject implements Parcelable {
    private String subjectName;
    private int totalMarks;
    private int obtainedMarks;

    public Subject(String subjectName, int totalMarks, int obtainedMarks) {
        this.subjectName = subjectName;
        this.totalMarks = totalMarks;
        this.obtainedMarks = obtainedMarks;
    }

    // Getters
    public String getSubjectName() { return subjectName; }
    public int getTotalMarks() { return totalMarks; }
    public int getObtainedMarks() { return obtainedMarks; }

    // --- Parcelable Implementation ---
    protected Subject(Parcel in) {
        subjectName = in.readString();
        totalMarks = in.readInt();
        obtainedMarks = in.readInt();
    }

    public static final Creator<Subject> CREATOR = new Creator<Subject>() {
        @Override
        public Subject createFromParcel(Parcel in) {
            return new Subject(in);
        }

        @Override
        public Subject[] newArray(int size) {
            return new Subject[size];
        }
    };

    @Override
    public int describeContents() {
        return 0;
    }

    @Override
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeString(subjectName);
        dest.writeInt(totalMarks);
        dest.writeInt(obtainedMarks);
    }
}