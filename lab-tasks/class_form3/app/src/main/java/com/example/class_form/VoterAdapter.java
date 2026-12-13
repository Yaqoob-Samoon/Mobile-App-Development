package com.example.class_form;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.TextView;

import java.util.List;

public class VoterAdapter extends BaseAdapter {

    private Context context;
    private List<Voter> voters;

    public VoterAdapter(Context context, List<Voter> voters) {
        this.context = context;
        this.voters = voters;
    }

    @Override
    public int getCount() {
        return voters.size();
    }

    @Override
    public Object getItem(int position) {
        return voters.get(position);
    }

    @Override
    public long getItemId(int position) {
        return position;
    }

    @Override
    public View getView(int position, View convertView, ViewGroup parent) {
        ViewHolder viewHolder;
        if (convertView == null) {
            convertView = LayoutInflater.from(context).inflate(R.layout.voter_layout, parent, false);
            viewHolder = new ViewHolder(convertView);
            convertView.setTag(viewHolder);
        } else {
            viewHolder = (ViewHolder) convertView.getTag();
        }

        Voter voter = voters.get(position);
        viewHolder.name.setText(voter.getName());
        viewHolder.cnic.setText("CNIC: " + voter.getCnic());
        viewHolder.party.setText("Party: " + voter.getPoliticalParty());

        return convertView;
    }

    private class ViewHolder {
        TextView name, cnic, party;

        public ViewHolder(View view) {
            name = view.findViewById(R.id.text_voter_name);
            cnic = view.findViewById(R.id.text_voter_cnic);
            party = view.findViewById(R.id.text_voter_party);
        }
    }
}
